package filepractice;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileOperator {

	public static void main(String[] args) {

		try {

//		mkdir()-Folder creation
			File createFolder = new File("C:\\Users\\ASUS\\eclipse-workspace\\File_Operator\\java.txt");
			System.out.println("Folder created : " + createFolder.mkdir());

//		mkdirs()-multiple folders creations

			File createFolder2 = new File(
					"C:\\Users\\ASUS\\eclipse-workspace\\File_Operator\\java.txt\\java2.txt\\java3.txt");
			System.out.println("Folders created : " + createFolder2.mkdirs());

//		isDirectory()-to identify the folder path

			File findFolderPath = new File("C:\\Users\\ASUS\\eclipse-workspace\\File_Operator\\java.txt");
			System.out.println("Folder Path : " + findFolderPath.isDirectory());

//		createNewFile()-create new file(file.txt)
			File createFile = new File("C:\\Users\\ASUS\\eclipse-workspace\\File_Operator\\java.txt\\sample.txt");
			System.out.println("File created : " + createFile.createNewFile());

//      fileWriter - import text into the file 

			FileWriter importText = new FileWriter(createFile);
			importText.write("HEllo World");
			importText.close();
			System.out.println("Text imported");

			// FileReader - to read the text
			FileReader readText = new FileReader(createFile);
			char[] c = new char[40];
			int len = readText.read(c);

			for (int i = 0; i < len; i++) {
				System.out.println(c[i]);
			}

//		delete()- delete the file
			File deleteFile = new File("C:\\Users\\ASUS\\eclipse-workspace\\File_Operator\\java.txt\\java2.txt");
			System.out.println(deleteFile.delete());

//		listFiles()-Folder path

			File listFolderPath = new File("D:\\vichu_claz");
			File[] paths = listFolderPath.listFiles();

			for (File x : paths) {
				System.out.println(x);

			}

//		list()-Folder names
			File listFolderNames = new File("D:\\vichu_claz");
			String[] names = listFolderNames.list();

			for (String x : names) {
				System.out.println(x);
			}

		} catch (IOException e) {
			System.out.println(e);
		}
//		isFile()- check the file found
//		isHidden()-to check the Hidden folder

	}

}
