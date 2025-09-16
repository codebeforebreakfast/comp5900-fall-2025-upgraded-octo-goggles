/*
 * Released under MIT license.
 */
package comp2100_simple_networking_01;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

public class UDPClient {
	public static void main(String[] args) {
		String serverHostname = "localhost"; // The server's hostname or IP address
		int serverPort = 9876; // The server's port

		try (DatagramSocket clientSocket = new DatagramSocket()) {
			InetAddress serverAddress = InetAddress.getByName(serverHostname);

			String message = "Hello UDP Server!";
			byte[] sendData = message.getBytes();

			DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, serverAddress, serverPort);
			clientSocket.send(sendPacket);
			System.out.println("Sent to server: " + message);

			byte[] receiveData = new byte[1024];

			DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
			//DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length + 1);

			clientSocket.receive(receivePacket); // Blocks until a packet is received

			String response = new String(receivePacket.getData(), 0, receivePacket.getLength());
			System.out.println("Received from server: " + response);

		} catch (UnknownHostException e) {
			System.err.println("Unknown host: " + e.getMessage());
		} catch (SocketException e) {
			System.err.println("Socket error: " + e.getMessage());
		} catch (IOException e) {
			System.err.println("I/O error: " + e.getMessage());
		} 
		/*catch (IllegalArgumentException e) {
			System.err.println("Parameter error: " + e.getMessage());
		}*/
	}
}