import java.util.*;

class Student{
	private String regNo;
	private String name;
	private String nic;
	
	private int prfMarks;
	private int dbmsMarks;
	
	Student(){
		
	}
	
	public Student(String regNo,String name,String nic){
		this.regNo=regNo;
		this.name=name;
		this.nic=nic;
		this.prfMarks=-2;
		this.dbmsMarks=-2;
	}
	
	public Student(String regNo,String name,String nic,int prfMarks,int dbmsMarks){
		this.regNo=regNo;
		this.name=name;
		this.nic=nic;
		this.prfMarks=-2;
		this.dbmsMarks=-2;
	}
	
	public void setRegNo(String regNo){
		this.regNo=regNo;
	}
	public void setNIC(String nic){
		this.nic=nic;
	}
	public void setName(String name){
		this.name=name;
	}
	public void setPRFMarks(int prfMarks){
		this.prfMarks=prfMarks;
	}
	public void setDBMSMarks(int dbmsMarks){
		this.dbmsMarks=dbmsMarks;
	}
	
	public String getRegNo(){
		return this.regNo;
	}
	public String getNIC(){
		return this.nic;
	}
	public String getName(){
		return this.name;
	}
	public int getPRFMarks(){
		return this.prfMarks;
	}
	public int getDBMSMarks(){
		return this.dbmsMarks;
	}
}

class StudentManagementSystem {
    // Batch status
    public static final int ENROLLMENTOPEN = 1;
    public static final int ENROLLMENTCLOSED = 0;

    // Batch data
    static int[] batchNoArray = { 105, 106, 107, 108, 109, 110 };
    static int[] batchStatusArray = { 0, 0, 0, 0, 1, 1 };
    static int[] batchStudentCountArray = { 25, 25, 25, 25, 25, 25 };
    
    
    
//Create Array Object------------------------------------------------------------------------------
	static Student[] studentObjectArray=new Student[3];
	
//Insert Sample Data in Object Array--------------------------------------------------------------
	static{
		studentObjectArray[0] = new Student("PR24110001","Limasha","200431502420",78,90);
		studentObjectArray[1] = new Student("PR24110002","Saranga","200425004344",34,85);
		studentObjectArray[2] = new Student("OR24110003","Pawani","200425098344",50,60);
	}

//Obaject Array Extation Method--------------------------------------------------------------------
	public static void objectArrayExtation(){
		Student[] tempStudentObjectArray=new Student[studentObjectArray.length+1];
		for (int i = 0; i < studentObjectArray.length ; i++){
			tempStudentObjectArray[i]=studentObjectArray[i];
		}
		studentObjectArray=tempStudentObjectArray;	
	}
//Method to delete a specific Student in Student Object Array
	public static void deleteStudent(int index) {
    Student[] tempcr = new Student[studentObjectArray.length - 1];

    for (int i = 0, j = 0; i < studentObjectArray.length; i++) {
        if (i == index) continue; 
        tempcr[j++] = studentObjectArray[i];
    }
	studentObjectArray=tempcr;
    //return studentArray;
	}


    // Student data
	/*static String[] regNoArray = {
            "PR24105001", "PR24105002", "PR24105003", "PR24105004", "PR24105005",
            "PR24105006", "PR24105007", "PR24105008", "PR24105009", "PR24105010",
            "OR24105011", "OR24105012", "OR24105013", "OR24105014", "OR24105015",
            "PR24105016", "PR24105017", "PR24105018", "OR24105019", "OR24105020",
            "PR24105021", "PR24105022", "OR24105023", "OR24105024", "PR24105025",
            "PR24106001", "PR24106002", "PR24106003", "PR24106004", "PR24106005",
            "PR24106006", "PR24106007", "PR24106008", "PR24106009", "PR24106010",
            "OR24106011", "OR24106012", "OR24106013", "OR24106014", "OR24106015",
            "PR24106016", "PR24106017", "PR24106018", "OR24106019", "OR24106020",
            "PR24106021", "PR24106022", "OR24106023", "OR24106024", "PR24106025",
            "PR24107001", "PR24107002", "PR24107003", "PR24107004", "PR24107005",
            "PR24107006", "PR24107007", "PR24107008", "PR24107009", "PR24107010",
            "OR24107011", "OR24107012", "OR24107013", "OR24107014", "OR24107015",
            "PR24107016", "PR24107017", "PR24107018", "OR24107019", "OR24107020",
            "PR24107021", "PR24107022", "OR24107023", "OR24107024", "PR24107025",
            "PR24108001", "PR24108002", "PR24108003", "PR24108004", "PR24108005",
            "PR24108006", "PR24108007", "PR24108008", "PR24108009", "PR24108010",
            "OR24108011", "OR24108012", "OR24108013", "OR24108014", "OR24108015",
            "PR24108016", "PR24108017", "PR24108018", "OR24108019", "OR24108020",
            "PR24108021", "PR24108022", "OR24108023", "OR24108024", "PR24108025",
            "PR24109001", "PR24109002", "PR24109003", "PR24109004", "PR24109005",
            "PR24109006", "PR24109007", "PR24109008", "PR24109009", "PR24109010",
            "OR24109011", "OR24109012", "OR24109013", "OR24109014", "OR24109015",
            "PR24109016", "PR24109017", "PR24109018", "OR24109019", "OR24109020",
            "PR24109021", "PR24109022", "OR24109023", "OR24109024", "PR24109025",
            "PR24110001", "PR24110002", "PR24110003", "PR24110004", "PR24110005",
            "PR24110006", "PR24110007", "PR24110008", "PR24110009", "PR24110010",
            "OR24110011", "OR24110012", "OR24110013", "OR24110014", "OR24110015",
            "PR24110016", "PR24110017", "PR24110018", "OR24110019", "OR24110020",
            "PR24110021", "PR24110022", "OR24110023", "OR24110024", "PR24110025"

    };

    static String[] nicArray = {
            "199501012345", "199503153872", "199506202198", "199509102983", "199511258739",
            "199512303498", "199502183764", "199504223198", "199508153210", "199510293417",
            "199601102375", "199604182938", "199606243879", "199608142178", "199610312475",
            "199611173452", "199603293481", "199605083217", "199607232198", "199609192375",
            "199701212483", "199703132487", "199706253478", "199708083298", "199710243651",
            "199712152983", "199702182734", "199704293187", "199705142375", "199709083751",
            "199801032874", "199803232871", "199806193428", "199808013764", "199810242374",
            "199812302984", "199802152348", "199805213471", "199807172398", "199811283472",
            "199901122471", "199903052984", "199906213874", "199908093412", "199910273894",
            "199912153482", "199902202394", "199904163874", "199907293481", "199911083479",
            "200001112374", "200003143478", "200006293874", "200008103471", "200010252984",
            "200012043894", "200002193874", "200004212374", "200005183492", "200007153871",
            "200101232984", "200103083471", "200106273894", "200108123984", "200110043728",
            "200112213874", "200102253471", "200104103874", "200105293784", "200107202983",
            "200201013874", "200203253471", "200206143874", "200208083471", "200210293874",
            "200212183471", "200202103874", "200204123894", "200205283471", "200207153874",
            "200301093874", "200303283471", "200306153874", "200308123471", "200310083874",
            "200312243471", "200302273874", "200304203471", "200305123874", "200307213471",
            "200401153874", "200403123471", "200406293874", "200408083471", "200410213874",
            "200412153471", "200402203874", "200404273471", "200405143874", "200407183471",
            "200501023874", "200503193471", "200506153874", "200508213471", "200510083874",
            "200512293471", "200502123874", "200504153471", "200505283874", "200507173471",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200512345678", "199909876543", "199812346789", "200010203040", "200608789012",
            "200012345678", "199812345679", "199902345678", "199712345670", "200102345671",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200512345678", "199909876543", "199812346789", "200010203040", "200608789012",
            "200012345678", "199812345679", "199902345678", "199712345670", "200102345671",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678"
        };

    static String[] nameArray = {
            "Gunawardena Weerasinghe", "Senanayake Silva", "Silva Kumara", "Kumara Herath", "Rathnayake Herath",
            "Wijesinghe Bandara", "Rajapaksha Herath", "Senanayake Karunaratne", "Karunaratne Jayasinghe",
            "Gunawardena Silva",
            "Weerasinghe Rajapaksha", "Silva Rathnayake", "Fernando Perera", "Kumara Abeysekera",
            "Ekanayake Rathnayake",
            "Herath Gunawardena", "Abeysekera Silva", "Weerasinghe Silva", "Jayasinghe Dias", "Bandara Rathnayake",
            "Silva Perera", "De Silva Dias", "Abeysekera Jayasinghe", "Rajapaksha Senanayake", "Kumara Karunaratne",
            "Silva Abeysekera", "Jayasinghe Bandara", "Rathnayake Kumara", "Weerasinghe Rajapaksha",
            "Senanayake Herath",
            "Perera Ekanayake", "Herath Jayasinghe", "Kumara Gunawardena", "Abeysekera Silva", "Dias Fernando",
            "Karunaratne Weerasinghe", "Ekanayake Bandara", "Rajapaksha Kumara", "Silva De Silva",
            "Gunawardena Rathnayake",
            "Bandara Karunaratne", "Fernando Perera", "De Silva Silva", "Rajapaksha Gunawardena", "Herath Weerasinghe",
            "Karunaratne Dias", "Jayasinghe Silva", "Senanayake Abeysekera", "Silva Jayasinghe", "Rathnayake Kumara",
            "Gunawardena Kumara", "Rajapaksha Silva", "Perera Jayasinghe", "Silva Ekanayake", "Dias Senanayake",
            "Herath Abeysekera", "Rathnayake Fernando", "Kumara Herath", "Weerasinghe Silva", "Senanayake Karunaratne",
            "Abeysekera Silva", "Bandara Gunawardena", "Karunaratne Weerasinghe", "Perera Herath", "Fernando Dias",
            "Weerasinghe Gunawardena", "Rathnayake Kumara", "Senanayake Fernando", "Silva Bandara", "Herath Rajapaksha",
            "Kumara Jayasinghe", "Abeysekera Perera", "Rathnayake Jayasinghe", "Kumara Weerasinghe",
            "Rajapaksha Ekanayake",
            "Fernando Rajapaksha", "Silva Gunawardena", "Perera Wijesinghe", "Herath Abeysekera",
            "Rajapaksha Ekanayake",
            "Karunaratne Silva", "Weerasinghe Fernando", "Silva Bandara", "Abeysekera Weerasinghe",
            "Kumara Karunaratne",
            "Dias Rajapaksha", "Herath Perera", "Rathnayake Gunawardena", "Ekanayake Jayasinghe", "Gunawardena Silva",
            "Rajapaksha Perera", "Karunaratne Jayasinghe", "Weerasinghe Abeysekera", "Rathnayake Fernando",
            "Kumara Herath",
            "Silva Weerasinghe", "Herath Karunaratne", "Abeysekera Silva", "Gunawardena Ekanayake",
            "Weerasinghe Kumara",
            "Weerasinghe Kumara", "Rajapaksha Abeysekera", "Gunawardena Perera", "Karunaratne Silva",
            "Herath Wijesinghe",
            "Rathnayake Ekanayake", "Silva Fernando", "Abeysekera Rajapaksha", "Fernando Bandara", "Perera Herath",
            "Weerasinghe Jayasinghe", "Silva Karunaratne", "Rathnayake Gunawardena", "Herath Kumara",
            "Abeysekera Silva",
            "Ekanayake Bandara", "Rajapaksha Fernando", "Gunawardena Weerasinghe", "Kumara Karunaratne", "Silva Dias",
            "Perera Weerasinghe", "Karunaratne Rajapaksha", "Jayasinghe Silva", "Rathnayake Perera", "Silva Ekanayake",
            "Silva Karunaratne", "Herath Fernando", "Kumara Jayasinghe", "Weerasinghe Perera", "Abeysekera Rajapaksha",
            "Rathnayake Karunaratne", "Ekanayake Bandara", "Gunawardena Perera", "Silva Wijesinghe",
            "Rajapaksha Jayasinghe",
            "Rathnayake Fernando", "Karunaratne Kumara", "Perera Silva", "Gunawardena Ekanayake", "Bandara Rajapaksha",
            "Silva Herath", "Rathnayake Weerasinghe", "Perera Gunawardena", "Herath Karunaratne", "Silva Rajapaksha",
            "Ekanayake Kumara", "Bandara Herath", "Weerasinghe Rajapaksha", "Karunaratne Abeysekera", "Perera Dias",

    };

    static int[] prfArray = {
            85, 39, -1, 72, 44,
            91, 60, 38, 95, 49,
            -1, 67, 23, 58, 88,
            81, 73, 29, 62, -1,
            79, 53, 94, 47, 35,
            93, 15, -1, 82, 45,
            88, 23, 79, 37, -1,
            68, 100, 59, 29, 92,
            12, 77, 38, 66, 9,
            84, 51, 32, -1, 97,
            95, -1, 63, 88, 32,
            76, 97, 54, -1, 23,
            90, 35, 81, 61, 44,
            67, 100, 17, 85, 29,
            70, 42, -1, 60, 86,
            86, 57, 91, 35, -1,
            76, 48, 94, 23, 69,
            -1, 80, 55, 88, 32,
            100, 67, 43, -1, 90,
            60, 77, 25, 71, 84,
            92, 68, 59, 85, 63,
            76, 91, 70, 84, 63,
            72, 89, 45, 81, 77,
            68, 63, 88, 75, 90,
            57, 79, 92, 62, 100,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2

    };

    static int[] dbmsArray = {
            66, 45, 93, 58, -1,
            37, 88, 21, 79, 40,
            76, 54, -1, 69, 92,
            25, 84, 33, 60, 71,
            59, -1, 98, 27, 48,
            35, 91, 60, -1, 72,
            49, 26, 80, 14, 89,
            67, -1, 31, 94, 53,
            78, 5, 90, 24, 86,
            39, -1, 61, 73, 100,
            38, 91, -1, 74, 55,
            82, 66, 49, 99, 13,
            80, 70, 93, 36, 59,
            85, 47, 90, -1, 22,
            77, 34, 63, 100, 29,
            79, 62, 87, -1, 54,
            46, 99, 39, 70, -1,
            75, 83, 58, 92, 30,
            91, 40, 63, 95, 68,
            -1, 66, 21, 88, 37,
            67, 91, 85, 73, 70,
            63, 76, 88, 55, 64,
            79, 80, 59, 92, 68,
            100, 77, 83, 45, 62,
            66, 59, 78, 85, 56,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2
    };*/

//Search GPA Marks------------------------------------------------------------------------------------------------------------------------------------
	public static double searchGPA(int i,int j){ 
		double prfGPA=0;
		double dbmsGPA=0;
		double gpa=0;
		
		if(i>=90){
			prfGPA=4.25;
		}else if(i>=80){
			prfGPA=4.00;
		}else if(i>=75){
			prfGPA=3.70;
		}else if(i>=70){
			prfGPA=3.30;
		}else if(i>=65){
			prfGPA=3.00;
		}else if(i>=60){
			prfGPA=2.70;
		}else if(i>=55){
			prfGPA=2.30;		
		}else if(i>=50){
			prfGPA=2.00;
		}else if(i>=45){
			prfGPA=1.70;
		}else if(i>=40){
			prfGPA=1.30;
		}else if(i>=30){
			prfGPA=1.00;
		}else if(i>=20){
			prfGPA=0.70;
		}
		
		if(j>=90){
			dbmsGPA=4.25;
		}else if(j>=80){
			dbmsGPA=4.00;
		}else if(j>=75){
			dbmsGPA=3.70;
		}else if(j>=70){
			dbmsGPA=3.30;
		}else if(j>=65){
			dbmsGPA=3.00;
		}else if(j>=60){
			dbmsGPA=2.70;
		}else if(j>=55){
			dbmsGPA=2.30;		
		}else if(j>=50){
			dbmsGPA=2.00;
		}else if(j>=45){
			dbmsGPA=1.70;
		}else if(j>=40){
			dbmsGPA=1.30;
		}else if(j>=30){
			dbmsGPA=1.00;
		}else if(j>=20){
			dbmsGPA=0.70;
		}
		
		gpa=(prfGPA+dbmsGPA)/2;
		return gpa;
	}

	public static int[] appendInt(int br[],int appendValue){
		int[] tempbr=new int[br.length+1];
		for(int i=0;i<br.length;i++){
			tempbr[i]=br[i];
		}
		tempbr[br.length]=appendValue;
		br=tempbr;
		return br;
	}
	
//Method to append String Values to a String Array
	public static String[] appendString(String brr[],String appendValue){
		String[] tempbrr=new String[brr.length+1];
		for(int i=0;i<brr.length;i++){
			tempbrr[i]=brr[i];
		}
		tempbrr[brr.length]=appendValue;
		brr=tempbrr;
		return brr;
	}

//Boolean Search Method--------------------------------------------------------------------------------------------------------------------------------------------------------------
	public static boolean search(String[] ar, String id){
		for (int i = 0; i < ar.length; i++){
			if(id.equalsIgnoreCase(ar[i])){
				return true;
			}
		}
		return false;
	}

//Clear Console Method-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	public final static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            e.printStackTrace();
            // Handle any exceptions.
        }
    }


//Start Main-------------------------------------------------------------------------------------------------------------------------------------
	public static void main(String args[]){
		Scanner input=new Scanner(System.in);
		
//Home Page----------------------------------------------------------------------------------------------------------
		L1:do{
			System.out.println(" _________________________________________________");
			System.out.println("|         iCET Student Management System          |");
			System.out.println(" -------------------------------------------------");

			System.out.println();
		
			System.out.println("[1] Student Management");
			System.out.println("[2] Batch Management");
			System.out.println("[3] Grade Management");
			System.out.println("[4] Report Generator");
			System.out.println("[5] Exit");
			System.out.println();
			
			System.out.print("Enter an option to continue > ");
			int op=input.nextInt();
			
			clearConsole();
			
//Student Management Page---------------------------------------------------------------------------------------------------
			if(op==1){
				L2:do{
					System.out.println(" _________________________________________________");
					System.out.println("|               Student Management                |");
					System.out.println(" -------------------------------------------------");
					System.out.println();
					
					System.out.println("[1] Add Student");
					System.out.println("[2] Update Student");
					System.out.println("[3] View Student Profile");
					System.out.println("[4] Delete Student Profile");
					System.out.println("[5] Exit");
				
					System.out.println();
					System.out.print("Enter an option to continue -> ");
					int option=input.nextInt();
					
					clearConsole();
					
//Add Student Page------------------------------------------------------------------------------------------------------------------------
					if(option==1){
						System.out.println(" _________________________________________________");
						System.out.println("|                   Add Student                   |");
						System.out.println(" -------------------------------------------------");
						System.out.println();
						
						L3:do{
							System.out.print("Enter Batch Number (Student should be added) :");
							int batchNo=input.nextInt();
							
//Search Batch No Open Or Close--------------------------------------------------------------------------------------------------------------------							
							for(int i=0;i<batchNoArray.length;i++){
								if(batchNo==batchNoArray[i]){
									if(batchStatusArray[i]==ENROLLMENTCLOSED){
										System.out.println("\t Students cannot be added to this batch because enrollment is closed.");
										L4:do{
											System.out.print("Do you want to add student to another Batch (Y/N): ");
											char ch=input.next().charAt(0);
												if(ch=='Y'||ch=='y'){
													continue L3;
												}else if(ch=='N'||ch=='n'){
													continue L1;
												}else{
													System.out.println("Invalid input../try again");
												continue L3;
											}
										}while(true);
									}else if(batchStatusArray[i]==ENROLLMENTOPEN){
										System.out.print("Enter student NIC :");
										String nic=input.next();

//Check Student NIC Number---------------------------------------------------------------------------------------------------------------------										
    
										boolean isDuplicate=false;
										
										for(int x=0;x<studentObjectArray.length;x++){
											if(studentObjectArray[x] != null && nic.equals(studentObjectArray[x].getNIC())){
												isDuplicate=true;
												break;
											}
										}
										
										if(isDuplicate){
												System.out.println("\t This student is already added to the system.");
										}else{
												System.out.print("Enter student name :");
												String name=input.next();
												
//Create Register Number--------------------------------------------------------------------------------------------------------------------------												
												int lecModeNum=-1;
												String lecMode="";
												System.out.print("Enter lecture mode (1-PHYSICAL 0-ONLINE):");
												lecModeNum=input.nextInt();
													if(lecModeNum==1){
														lecMode="PR";
													}else if(lecModeNum==0){
														lecMode="OR";
													}
												
													String register = lecMode+"24"+batchNo; 
													int max = 0;
													for (Student regNo : studentObjectArray) {
														if (regNo.getRegNo().startsWith(register)){
															String last3igits = regNo.getRegNo().substring(6); 
															int number = Integer.parseInt(last3igits);
															if (number > max){
																max = number;
															}
														}
													}
													max+=1;
													String newRegNo="";
												if(max<10){
													newRegNo=register+"00"+max;
													System.out.println("\t Student Register No - "+newRegNo);
												}else if(max<100){
													newRegNo=register+"0"+max;
													System.out.println("\t Student Register No - "+newRegNo);
												}else{
													newRegNo=register+max;
													System.out.println("\t Student Register No - "+newRegNo);
												}		
												System.out.println();
												
// Set regNO,nic,name set in Array Object-------------------------------------------------------------

												objectArrayExtation();
												studentObjectArray[studentObjectArray.length-1] = new Student(newRegNo,nic,name);		
											}
											
											L4:do{
											System.out.print("Do you want to add student to another Batch (Y/N): ");
											char ch=input.next().charAt(0);
												if(ch=='Y'||ch=='y'){
													clearConsole();
													continue L3;
												}else if(ch=='N'||ch=='n'){
													clearConsole();
													continue L1;
												}else{
													System.out.println("Invalid input../try again");
												continue L3;
												}
											}while(true);
											
//Add To Another Batch--------------------------------------------------------------------------------------------------------------------------------------											
										
									}
								}
							}
							
							clearConsole();
							
						}while(true);
						
//Update Student Page-------------------------------------------------------------------------------------------------------------------------------------------------						
					}else if(option==2){
						System.out.println(" _________________________________________________");
						System.out.println("|                   Update Student                |");
						System.out.println(" -------------------------------------------------");
						System.out.println();
						L5:do{
							System.out.print("Enter Student Registration No : ");
							String regNo=input.next();
						
//Check Register Number & Print Name and NIC number-----------------------------------------------------------------------------------------						
							
							int x=-1;
							for(int i=0;i<studentObjectArray.length;i++){
								if(studentObjectArray[i].getRegNo().equals(regNo)){
									x=i;
									break;
								}
							}
							
							if(x==-1){
								System.out.println("This student does not exist in the system.");
							}else{
								System.out.println("Student Name  : " + studentObjectArray[x].getName());
								System.out.println("Student NIC   : " + studentObjectArray[x].getNIC());
							
							
//Select a Option want to Change Name or NIC--------------------------------------------------------------------------------------------------------
								System.out.println();
								System.out.println("What do you want to update ?");
								System.out.println("\t(01) Student Name");
								System.out.println("\t(02)Student NIC");
						
								System.out.println();
								System.out.print("Enter your option - ");
								int option1=input.nextInt();
								
								clearConsole();
								
//Update Student Name------------------------------------------------------------------------------------------------------------------								
								if(option1==1){
									System.out.println();
									System.out.println("Student Name Update");
									System.out.println("===================");
									System.out.println();
									
									System.out.println("Registration No : "+studentObjectArray[x].getRegNo());
									System.out.println("Student NIC : "+studentObjectArray[x].getNIC());
									System.out.println("Student Current Name :"+studentObjectArray[x].getName());
									
									System.out.println();
									System.out.print("Enter student name to update - ");
									String name=input.next();
									
									studentObjectArray[x].setName(name);
									
									System.out.println("\t Student name updated successfully...");
								
//Update Student NIC Number	-------------------------------------------------------------------------------------------------------------------
								}else if(option==2){
									System.out.println();
									System.out.println("Student NIC Update");
									System.out.println("==================");
									System.out.println();
									
									System.out.println("Registration No : "+studentObjectArray[x].getRegNo());
									System.out.println("Student Name : "+studentObjectArray[x].getName());
									System.out.println("Student Current NIC :"+studentObjectArray[x].getNIC());
									
									System.out.println();
									System.out.print("Enter student NIC to update - ");
									String nic=input.next();
									
									studentObjectArray[x].setNIC(nic);
									
									System.out.println("\t This student is already added to the system...");
										
								}
							}
								
//Update to Another Student Details-------------------------------------------------------------------------------------------------------------------								
							L4:do{
								System.out.print("Do you want to update another student details(Y/N): ");
								char ch=input.next().charAt(0);
								if(ch=='Y'||ch=='y'){
									continue L5;
								}else if(ch=='N'||ch=='n'){
									continue L1;
								}else{
									System.out.println("Invalid input../try again");
									continue L5;
								}
							}while(true);
						}while(true);						
						
//View Profile Student Page-----------------------------------------------------------------------------------------------------------------------------------------						
					}else if(option==3){
						System.out.println(" _________________________________________________");
						System.out.println("|                View Profile Student             |");
						System.out.println(" -------------------------------------------------");
						System.out.println();
						
						L6:do{
							System.out.print("Enter Student Registration No : ");
							String regNo=input.next();
//Check Register Number & Output student's data-------------------------------------------------------------------------------------------------------------						
							
							System.out.println();
							int x=-1;
							for(int i=0;i<studentObjectArray.length;i++){
								if(studentObjectArray[i].getRegNo().equals(regNo)){
									x=i;
									break;
								}
							}
								
								if(x==-1){
								System.out.println("This student does not exist in the system.");
								}else{
									System.out.println("Registration No : "+studentObjectArray[x].getRegNo());
									System.out.println("Student Name : "+studentObjectArray[x].getName());
									System.out.println("Student NIC : "+studentObjectArray[x].getNIC());
									
									if(studentObjectArray[x].getPRFMarks()==-1){
										System.out.println("Absent"); 
									}else if(studentObjectArray[x].getPRFMarks()==-2){
										System.out.println("Not Conducted");
									}else{
										System.out.println("Student PRF Marks : "+studentObjectArray[x].getPRFMarks());
									}
									if(studentObjectArray[x].getDBMSMarks()==-1){
										System.out.println("Absent"); 
									}else if(studentObjectArray[x].getDBMSMarks()==-2){
										System.out.println("Not Conducted");
									}else{
										System.out.println("Student PRF Marks : "+studentObjectArray[x].getDBMSMarks());
									}
//searchGPA Method Calling Statment----------------------------------------------------------------------------------------------------------							
									System.out.println("Student GPA : "+searchGPA(studentObjectArray[x].getPRFMarks(),studentObjectArray[x].getDBMSMarks()));
									
								}					
								System.out.println();
							L4:do{
								System.out.print("Do you want to update another student details(Y/N): ");
								char ch=input.next().charAt(0);
								if(ch=='Y'||ch=='y'){
									continue L6;
								}else if(ch=='N'||ch=='n'){
									continue L1;
								}else{
									System.out.println("Invalid input../try again");
									continue L6;
								}
							}while(true);
						}while(true);
//Delete Student Profile Page--------------------------------------------------------------------------------------------------------------------					
					}else if(option==4){
						System.out.println(" _________________________________________________");
						System.out.println("|               Delete Student Profile            |");
						System.out.println(" -------------------------------------------------");
						System.out.println();

//Check Register Number---------------------------------------------------------------------------------------------------------------------													
						L7:do{
							System.out.print("Enter Student Registration No : ");
							String regNo=input.next();
							System.out.println();
							
							int x=-1;
							for(int i=0;i<studentObjectArray.length;i++){
								if(studentObjectArray[i].getRegNo().equals(regNo)){
									x=i;
									break;
								}
							}
							
//Print Details This Register Number---------------------------------------------------------------------------------------------------------------------							
							if(x==-1){
								System.out.println("This student does not exist in the system.");
							}else{
								System.out.println("Registration No : "+studentObjectArray[x].getRegNo());
								System.out.println("Student Name : "+studentObjectArray[x].getName());
								System.out.println("Student NIC : "+studentObjectArray[x].getNIC());
								
								if(studentObjectArray[x].getPRFMarks()==-1){
									System.out.println("Absent"); 
								}else if(studentObjectArray[x].getPRFMarks()==-2){
									System.out.println("Not Conducted");
								}else{
									System.out.println("Student PRF Marks : "+studentObjectArray[x].getPRFMarks());
								}
								if(studentObjectArray[x].getDBMSMarks()==-1){
									System.out.println("Absent"); 
								}else if(studentObjectArray[x].getDBMSMarks()==-2){
									System.out.println("Not Conducted");
								}else{
									System.out.println("Student PRF Marks : "+studentObjectArray[x].getDBMSMarks());
								}
								
								System.out.println("Student GPA : "+searchGPA(studentObjectArray[x].getPRFMarks(),studentObjectArray[x].getDBMSMarks()));
								System.out.println();
//Delete Details This Register Number---------------------------------------------------------------------------------------------------------								
								do{
									System.out.print("Do you want to delete this student profile(Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										/*regNoArray[x]=regNoArray[x+1];
										nicArray[x]=nicArray[x+1];
										nameArray[x]=nameArray[x+1];*/
										
										deleteStudent(x);
									
										System.out.println("\t Student was successfully deleted from the system.");
										break;
									}else if(ch=='N'||ch=='n'){
										break;
									}else{
										System.out.println("Invalid input../try again");
										continue L7;
									}
								}while(true);
										
							}
							System.out.println();

//Delete Another Profile Details-----------------------------------------------------------------------------------------------------------------------							
							L4:do{
								System.out.print("Do you want to update another student details(Y/N): ");
								char ch=input.next().charAt(0);
								if(ch=='Y'||ch=='y'){
									continue L7;
								}else if(ch=='N'||ch=='n'){
									continue L1;
								}else{
									System.out.println("Invalid input../try again");
									continue L7;
								}
							}while(true);
						}while(true);	
							
					}else{
						L4:do{
							System.out.print("Do you want to update another student details(Y/N): ");
							char ch=input.next().charAt(0);
							if(ch=='Y'||ch=='y'){
								continue L1;
							}else if(ch=='N'||ch=='n'){
								continue L1;
							}else{
								System.out.println("Invalid input../try again");
								continue L1;
							}
						}while(true);
					}
				}while(true);
				
//Batch Management Page-----------------------------------------------------------------------------------------------------------------------------				
			}else if(op==2){
				L8:do{
					System.out.println(" _________________________________________________");
					System.out.println("|                Batch Management                 |");
					System.out.println(" -------------------------------------------------");
		
					System.out.println();
			
					System.out.println("[1] Add Batch");
					System.out.println("[2] Update Batch");
					System.out.println("[3] View Batches");
					System.out.println("[4] Exit");
					System.out.println();
			
					System.out.print("Enter an option to continue > ");
					int optionBatch=input.nextInt();
										
					clearConsole();
										
					if (optionBatch==1){
//Add Batch Page----------------------------------------------------------------------------------------------------------------------------------------
						
						System.out.println(" _________________________________________________");
						System.out.println("|                     Add Batch                   |");
						System.out.println(" -------------------------------------------------");
						System.out.println();
						
							L9:do{
								System.out.print("Enter Batch No: ");
								int batchNo=input.nextInt();
								System.out.println();
								
//Check Batch Number-------------------------------------------------------------------------------------------------------------------------------------							
								int x=0;
								for(int i=0;i<batchNoArray.length;i++){
									if(batchNo==batchNoArray[i]){
										System.out.println("Batch is already added to the system.");
										x=i;
									}
								}

								
//Add A New Batch----------------------------------------------------------------------------------------------------------------------------------------								
								if(x==0){
									batchNoArray=appendInt(batchNoArray,batchNo);
						
									batchStatusArray=appendInt(batchStatusArray,1);
				    
									batchStudentCountArray=appendInt(batchStudentCountArray,0);
					
									System.out.println("Batch was successfully added to the system.");
								}
								System.out.println();
								
//Add Another Batch----------------------------------------------------------------------------------------------------------------------------------								
								L4:do{
									System.out.print("Do you want to add another batch to the system (Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										continue L9;
									}else if(ch=='N'||ch=='n'){
										continue L1;
									}else{
										System.out.println("Invalid input../try again");
										continue L9;
									}
								}while(true);
							
							}while(true);	
							
//Update Batch Page----------------------------------------------------------------------------------------------------------------------------								
					}else if(optionBatch==2){
						System.out.println(" _________________________________________________");
						System.out.println("|                     Update Batch                |");
						System.out.println(" -------------------------------------------------");
						System.out.println();
						
						L10:do{
							System.out.print("Enter Batch No: ");
							int batchNo=input.nextInt();
							System.out.println();

//Check Batch Number------------------------------------------------------------------------------------------------------------------------------------							
							int x=-1;
							for(int i=0;i<batchNoArray.length;i++){
								if(batchNo==batchNoArray[i]){
									x=i;
								}
							}

//Update Batch Number-------------------------------------------------------------------------------------------------------------------------------------							
							if(x==-1){
								System.out.println("This Batch does not exist in the system.");	
							}else if(batchStatusArray[x]==ENROLLMENTOPEN){						
								System.out.println("Current Status : ENROLLMENT OPEN");
								L11:do{
									System.out.print("Do you want to change the batch status to ENROLLMENT CLOSED(Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										batchStatusArray[x]=ENROLLMENTCLOSED;
										System.out.println("\t Batch Status updated successfully...");
										break;
									}else if(ch=='N'||ch=='n'){
										break;
									}else{
										System.out.println("Invalid input../try again");
										continue L11;
									}
								}while(true);
							}else if(batchStatusArray[x]==ENROLLMENTCLOSED){
								System.out.println("Current Status : ENROLLMENT CLOSED");
								L12:do{
									System.out.print("Do you want to change the batch status to ENROLLMENT OPEN(Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										batchStatusArray[x]=ENROLLMENTOPEN;
										System.out.println("\t Batch Status updated successfully...");
										break;
									}else if(ch=='N'||ch=='n'){
										break;
									}else{
										System.out.println("Invalid input../try again");
										continue L12;
									}
								}while(true);
							}
							System.out.println();

//Update Another Batch Details--------------------------------------------------------------------------------------------------------------------------------							
							L4:do{
								System.out.print("Do you want to update another batch details(Y/N): ");
								char ch=input.next().charAt(0);
								if(ch=='Y'||ch=='y'){
									continue L10;
								}else if(ch=='N'||ch=='n'){
									continue L1;
								}else{
									System.out.println("Invalid input../try again");
									continue L10;
								}
							}while(true);
						}while(true);		
					}else if(optionBatch==3){
						
//View Batch Page--------------------------------------------------------------------------------------------------------------------------------------------						
						System.out.println(" _________________________________________________");
						System.out.println("|                     View Batch                  |");
						System.out.println(" -------------------------------------------------");
						System.out.println();
						
						L12:do{
							System.out.println();
							System.out.printf("%-20s %-20s %-20s %-20s\n","No","Batch Name","Student Count","Status");
							System.out.println("--------------------------------------------------------------------");
						
							String status="";
							for(int i=0;i<batchNoArray.length;i++){
								if(batchStatusArray[i]==0){
									status="ENROLLMENT CLOSED";
								}else{
									status="ENROLLMENT OPEN";
								}
								
								System.out.printf("%-20d %-20d %-20d %-20s\n",i+1,batchNoArray[i],batchStudentCountArray[i],status);
								System.out.println("-------------------------------------------------------------------------------");
							}
							
//Go To Home Page--------------------------------------------------------------------------------------------------------------------------------------------------------------------------							
							L4:do{
								System.out.print("Do you want to go to the home page(Y/N): ");
								char ch=input.next().charAt(0);
								if(ch=='Y'||ch=='y'){
									continue L1;
								}else if(ch=='N'||ch=='n'){
									continue L12;
								}else{
									System.out.println("Invalid input../try again");
									continue L1;
								}
							}while(true);
						}while(true);
					}else{
						L4:do{
							System.out.print("Do you want to go to the home page(Y/N): ");
							char ch=input.next().charAt(0);
							if(ch=='Y'||ch=='y'){
								continue L1;
							}else if(ch=='N'||ch=='n'){
								continue L8;
							}else{
								System.out.println("Invalid input../try again");
								continue L1;
							}
						}while(true);
					}
				}while(true);
				
//Grade Management Page--------------------------------------------------------------------------------------------------------------------------------				
			}else if(op==3){
				L13:do{
					System.out.println(" _________________________________________________");
					System.out.println("|                Greade Management                |");
					System.out.println(" -------------------------------------------------");
		
					System.out.println();
			
					System.out.println("[1] PRF Marks Update");
					System.out.println("[2] DBMS Marks Update");
					System.out.println("[3] Exit");
					System.out.println();
			
					System.out.print("Enter an option to continue > ");
					int optionGrade=input.nextInt();
				
					clearConsole();
				
					if(optionGrade==1){
						
//PRF Marks Update Page-------------------------------------------------------------------------------------------------------------------------------						
						System.out.println(" _________________________________________________");
						System.out.println("|                 PRF Marks Update                |");
						System.out.println(" -------------------------------------------------");
						System.out.println();
						
						L14:do{
							System.out.print("Enter Student Registration No : ");
							String regNo=input.next();
							System.out.println();

//Check Register Number--------------------------------------------------------------------------------------------------------------------------------------							
							int x=-1;
							for(int i=0;i<studentObjectArray.length;i++){
								if(studentObjectArray[i].getRegNo().equals(regNo)){
									x=i;
									break;
								}
							}
							
//Check PRF Marks & Update PRF Marks--------------------------------------------------------------------------------------------------------							
							if(x==-1){
								System.out.println("This student does not exist in the system.");
							}else{
								System.out.println("\t Registration No : "+studentObjectArray[x].getRegNo());
								System.out.println("\t Student Name : "+studentObjectArray[x].getName());
								System.out.println("\t Student NIC : "+studentObjectArray[x].getName());
								System.out.println();
								
								if(studentObjectArray[x].getPRFMarks()>0){
									System.out.println("This Student has already completed the PRF module.");
									System.out.println("\t PRF Marks : "+studentObjectArray[x].getPRFMarks());
								
									L15:do{
										System.out.print("Do you want to update this student's PRF marks?(Y/N): ");
										char ch=input.next().charAt(0);
										if(ch=='Y'||ch=='y'){
											System.out.print("\t Enter PRF marks : ");
											int newPRFMarks=input.nextInt();
											
											studentObjectArray[x].setPRFMarks(newPRFMarks);
											
											System.out.println("\t This student PRF Marks updated successfully...");
											break;
										}else if(ch=='N'||ch=='n'){
											continue L13;
										}else{
											System.out.println("Invalid input../try again");
											continue L15;
										}
									}while(true);
									
								}else if(studentObjectArray[x].getPRFMarks()==-2){
									System.out.print("\t Enter PRF marks : ");
									int prfMarks=input.nextInt();
									
									studentObjectArray[x].setPRFMarks(prfMarks);
									
									System.out.println("\t This student PRF Marks updated successfully...");
								
								}else if(studentObjectArray[x].getPRFMarks()==-1){
									System.out.println("\t This student was absent from the exam. You can update the marks if they participate in it...");
									System.out.print("\t Enter PRF marks : ");
									int absentPRFMarks=input.nextInt();
									
									studentObjectArray[x].setPRFMarks(absentPRFMarks);
									
								}
							}
							System.out.println();
							
//Update Another PRF Marks--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------							
							L4:do{
							System.out.print("Do you want to update another student PRF marks(Y/N): ");
							char ch=input.next().charAt(0);
								if(ch=='Y'||ch=='y'){
									continue L14;
								}else if(ch=='N'||ch=='n'){
									continue L1;
								}else{
									System.out.println("Invalid input../try again");
									continue L14;
								}
							}while(true);
							
						}while(true);
					
//DBMS Marks Update Page----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------					
					}else if(optionGrade==2){
						System.out.println(" _________________________________________________");
						System.out.println("|                 DBMS Marks Update               |");
						System.out.println(" -------------------------------------------------");
						System.out.println();
						L16:do{
							System.out.print("Enter Student Registration No : ");
							String regNo=input.next();
							System.out.println();
							
//Check Regiser Number------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------							
							int x=-1;
							for(int i=0;i<studentObjectArray.length;i++){
								if(studentObjectArray[i].getRegNo().equals(regNo)){
									x=i;
									break;
								}
							}
							
							
//Check DBMS Marks & Update DBMS Marks---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------							
							if(x==-1){
								System.out.println("This student does not exist in the system.");
							}else{
								System.out.println("\t Registration No : "+studentObjectArray[x].getRegNo());
								System.out.println("\t Student Name : "+studentObjectArray[x].getName());
								System.out.println("\t Student NIC : "+studentObjectArray[x].getNIC());
								System.out.println();
								
								if(studentObjectArray[x].getDBMSMarks()>0){
									System.out.println("This Student has already completed the DBMS module.");
									System.out.println("\t DBMS Marks : "+studentObjectArray[x].getDBMSMarks());
								
									L15:do{
										System.out.print("Do you want to update this student's DBMS marks?(Y/N): ");
										char ch=input.next().charAt(0);
										if(ch=='Y'||ch=='y'){
											System.out.print("\t Enter DBMS marks : ");
											int newDBMSMarks=input.nextInt();
											
											studentObjectArray[x].setDBMSMarks(newDBMSMarks);
											
											System.out.println("\t This student DBMS Marks updated successfully...");
											break;
										}else if(ch=='N'||ch=='n'){
											continue L13;
										}else{
											System.out.println("Invalid input../try again");
											continue L15;
										}
									}while(true);
									
								}else if(studentObjectArray[x].getDBMSMarks()==-2){
									System.out.print("\t Enter DBMS marks : ");
									int dbmsMark=input.nextInt();
									
									studentObjectArray[x].setDBMSMarks(dbmsMark);
									
									System.out.println("\t This student DBMS Marks updated successfully...");
								
								}else if(studentObjectArray[x].getDBMSMarks()==-1){
									System.out.println("\t This student was absent from the exam. You can update the marks if they participate in it...");
									System.out.print("\t Enter DBMS marks : ");
									int absentDBMSMarks=input.nextInt();
									
									studentObjectArray[x].setDBMSMarks(absentDBMSMarks);
									
								}
							}
							System.out.println();
							
//Update Another DBMS Marks--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------							
							L4:do{
							System.out.print("Do you want to update another student DBMS marks(Y/N): ");
							char ch=input.next().charAt(0);
								if(ch=='Y'||ch=='y'){
									continue L16;
								}else if(ch=='N'||ch=='n'){
									continue L1;
								}else{
									System.out.println("Invalid input../try again");
									continue L16;
								}
							}while(true);
							
						}while(true);
																	
//Go To Home Page------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------							
					}else{
						L4:do{
							System.out.print("Do you want to go to the home page(Y/N): ");
							char ch=input.next().charAt(0);
							if(ch=='Y'||ch=='y'){
								continue L1;
							}else if(ch=='N'||ch=='n'){
								continue L13;
							}else{
								System.out.println("Invalid input../try again");
								continue L4;
							}
						}while(true);
					}	
				}while(true);
				
//Report Management	Page------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------							
			}else if(op==4){
				L17:do{
					System.out.println(" _________________________________________________");
					System.out.println("|                Report Generator                 |");
					System.out.println(" -------------------------------------------------");
	
					System.out.println();
		
					System.out.println("[1] Student Registration Report");
					System.out.println("[2] Batch-wise Student Report");
					System.out.println("[3] Industry Training Eligibility Report");
					System.out.println("[4] Exit");
					System.out.println();
					
					System.out.print("Enter an option to continue > ");
					int optionReport=input.nextInt();
					
					clearConsole();

//Student Registration Report Page-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------					
					if(optionReport==1){
						
						System.out.println(" __________________________________________________________________________________________________________________________");
						System.out.println("|                                             Student Registration Report                                                  |");
						System.out.println(" --------------------------------------------------------------------------------------------------------------------------");
						System.out.println();
						
						L18:do{
							System.out.println("_______________________________________________________________________________________________________________________");
							System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n","No","Registration No","Student Name","NIC","PRF Marks","DBMS Marks","GPA");
							System.out.println("-----------------------------------------------------------------------------------------------------------------------");
							
//Compare the names in the index-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------						
							for(int i=0;i<studentObjectArray.length-1;i++){
								for(int j=0;j<studentObjectArray.length-1;j++){
									if(studentObjectArray[j].getName().compareTo(studentObjectArray[j+1].getName())>0){
										Student temp=studentObjectArray[j];
										studentObjectArray[j]=studentObjectArray[j+1];
										studentObjectArray[j+1]=temp;
									}
								}
							}

//Prepare A Sort Table Report---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------							
							for(int i=0;i<studentObjectArray.length;i++){
								System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n",i+1,studentObjectArray[i].getRegNo(),studentObjectArray[i].getName(),studentObjectArray[i].getNIC(),studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks(),searchGPA(studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks()));
								System.out.println("-----------------------------------------------------------------------------------------------------------------------");
							}
													
							L4:do{
								System.out.print("Do you want to go to the home page(Y/N): ");
								char ch=input.next().charAt(0);
								if(ch=='Y'||ch=='y'){
									continue L1;
								}else if(ch=='N'||ch=='n'){
									continue L18;
								}else{
									System.out.println("Invalid input../try again");
									continue L4;
								}
							}while(true);
						}while(true);
					}else if(optionReport==2){
						
//Batch-wise Student Report Page------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------						
						L19:do{
							System.out.println(" __________________________________________________________________________________________________________________________");
							System.out.println("|                                                Batch-wise Student Report                                                 |");
							System.out.println(" --------------------------------------------------------------------------------------------------------------------------");
							System.out.println();
							
							System.out.println("[1] 105 Batch");
							System.out.println("[2] 106 Batch");
							System.out.println("[3] 107 Batch");
							System.out.println("[4] 108 Batch");
							System.out.println("[5] 109 Batch");
							System.out.println("[6] 110 Batch");
							System.out.println("[7] Exit");
							System.out.println();
							
							System.out.print("Enter an option to continue > ");
							int opBatch=input.nextInt();
							
							clearConsole();
							
							if(opBatch==1){

//105 Batch Student Report Page-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------								
								System.out.println(" __________________________________________________________________________________________________________________________");
								System.out.println("|                                                105 Batch Student Report                                                  |");
								System.out.println(" --------------------------------------------------------------------------------------------------------------------------");
								System.out.println();
								
								System.out.println("_______________________________________________________________________________________________________________________");
								System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n","No","Registration No","Student Name","NIC","PRF Marks","DBMS Marks","GPA");
								System.out.println("-----------------------------------------------------------------------------------------------------------------------");					
								
								
//Find Batch Number In Register Number---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------						
								int count=0;
								Student[] tempStudentObjectArray=new Student[studentObjectArray.length];
								for(int i=0;i<studentObjectArray.length-1;i++){	
									for (int j = 0; j < studentObjectArray.length-1 ; j++){							
										if(studentObjectArray[j].getName().compareTo(studentObjectArray[j+1].getName())>0)	{
											Student temp=studentObjectArray[j+1];
											studentObjectArray[j+1]=studentObjectArray[j];
											studentObjectArray[j]=temp;
										}
									}
								}

								for (int i = 0; i < studentObjectArray.length ; i++){
									String batchNumber= studentObjectArray[i].getRegNo().substring(4, 7); 
									int intBatchNumber =Integer.parseInt(batchNumber);
									

									if(intBatchNumber==105){
										System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n",i+1,studentObjectArray[i].getRegNo(),studentObjectArray[i].getName(),studentObjectArray[i].getNIC(),studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks(),searchGPA(studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks()));
										System.out.println("-----------------------------------------------------------------------------------------------------------------------");
										count++;
									}
								}
								
								L4:do{
									System.out.print("Do you want to another batch report(Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										continue L19;
									}else if(ch=='N'||ch=='n'){
										continue L1;
									}else{
										System.out.println("Invalid input../try again");
										continue L4;
									}
								}while(true);
							
							}else if(opBatch==2){
								
//106 Batch Student Report Page-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
								System.out.println(" __________________________________________________________________________________________________________________________");
								System.out.println("|                                                106 Batch Student Report                                                  |");
								System.out.println(" --------------------------------------------------------------------------------------------------------------------------");
								System.out.println();
								
								System.out.println("_______________________________________________________________________________________________________________________");
								System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n","No","Registration No","Student Name","NIC","PRF Marks","DBMS Marks","GPA");
								System.out.println("-----------------------------------------------------------------------------------------------------------------------");					
								
								
//Find Batch Number In Register Number---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------													
								int count=0;
								Student[] tempStudentObjectArray=new Student[studentObjectArray.length];
								for(int i=0;i<studentObjectArray.length-1;i++){	
									for (int j = 0; j < studentObjectArray.length-1 ; j++){							
										if(studentObjectArray[j].getName().compareTo(studentObjectArray[j+1].getName())>0)	{
											Student temp=studentObjectArray[j+1];
											studentObjectArray[j+1]=studentObjectArray[j];
											studentObjectArray[j]=temp;
										}
									}
								}

								for (int i = 0; i < studentObjectArray.length ; i++){
									String batchNumber= studentObjectArray[i].getRegNo().substring(4, 7); 
									int intBatchNumber =Integer.parseInt(batchNumber);
									

									if(intBatchNumber==106){
										System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n",i+1,studentObjectArray[i].getRegNo(),studentObjectArray[i].getName(),studentObjectArray[i].getNIC(),studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks(),searchGPA(studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks()));
										System.out.println("-----------------------------------------------------------------------------------------------------------------------");
										count++;
									}
								}
								
								L4:do{
									System.out.print("Do you want to another batch report(Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										continue L19;
									}else if(ch=='N'||ch=='n'){
										continue L1;
									}else{
										System.out.println("Invalid input../try again");
										continue L4;
									}
								}while(true);
							
							}else if(opBatch==2){
								
//107 Batch Student Report Page-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
								System.out.println(" __________________________________________________________________________________________________________________________");
								System.out.println("|                                                107 Batch Student Report                                                  |");
								System.out.println(" --------------------------------------------------------------------------------------------------------------------------");
								System.out.println();
								
								System.out.println("_______________________________________________________________________________________________________________________");
								System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n","No","Registration No","Student Name","NIC","PRF Marks","DBMS Marks","GPA");
								System.out.println("-----------------------------------------------------------------------------------------------------------------------");					
								
								
//Find Batch Number In Register Number---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------						
								
								int count=0;
								Student[] tempStudentObjectArray=new Student[studentObjectArray.length];
								for(int i=0;i<studentObjectArray.length-1;i++){	
									for (int j = 0; j < studentObjectArray.length-1 ; j++){							
										if(studentObjectArray[j].getName().compareTo(studentObjectArray[j+1].getName())>0)	{
											Student temp=studentObjectArray[j+1];
											studentObjectArray[j+1]=studentObjectArray[j];
											studentObjectArray[j]=temp;
										}
									}
								}

								for (int i = 0; i < studentObjectArray.length ; i++){
									String batchNumber= studentObjectArray[i].getRegNo().substring(4, 7); 
									int intBatchNumber =Integer.parseInt(batchNumber);
									

									if(intBatchNumber==107){
										System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n",i+1,studentObjectArray[i].getRegNo(),studentObjectArray[i].getName(),studentObjectArray[i].getNIC(),studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks(),searchGPA(studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks()));
										System.out.println("-----------------------------------------------------------------------------------------------------------------------");
										count++;
									}
								}
								
								L4:do{
									System.out.print("Do you want to another batch report(Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										continue L19;
									}else if(ch=='N'||ch=='n'){
										continue L1;
									}else{
										System.out.println("Invalid input../try again");
										continue L4;
									}
								}while(true);
							
							}else if(opBatch==2){
								
								
//108 Batch Student Report Page-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------								
								System.out.println(" __________________________________________________________________________________________________________________________");
								System.out.println("|                                                108 Batch Student Report                                                  |");
								System.out.println(" --------------------------------------------------------------------------------------------------------------------------");
								System.out.println();
								
								System.out.println("_______________________________________________________________________________________________________________________");
								System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n","No","Registration No","Student Name","NIC","PRF Marks","DBMS Marks","GPA");
								System.out.println("-----------------------------------------------------------------------------------------------------------------------");					
								
								
								
//Find Batch Number In Register Number---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------						
								
								int count=0;
								Student[] tempStudentObjectArray=new Student[studentObjectArray.length];
								for(int i=0;i<studentObjectArray.length-1;i++){	
									for (int j = 0; j < studentObjectArray.length-1 ; j++){							
										if(studentObjectArray[j].getName().compareTo(studentObjectArray[j+1].getName())>0)	{
											Student temp=studentObjectArray[j+1];
											studentObjectArray[j+1]=studentObjectArray[j];
											studentObjectArray[j]=temp;
										}
									}
								}

								for (int i = 0; i < studentObjectArray.length ; i++){
									String batchNumber= studentObjectArray[i].getRegNo().substring(4, 7); 
									int intBatchNumber =Integer.parseInt(batchNumber);
									

									if(intBatchNumber==108){
										System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n",i+1,studentObjectArray[i].getRegNo(),studentObjectArray[i].getName(),studentObjectArray[i].getNIC(),studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks(),searchGPA(studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks()));
										System.out.println("-----------------------------------------------------------------------------------------------------------------------");
										count++;
									}
								}
								
								L4:do{
									System.out.print("Do you want to another batch report(Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										continue L19;
									}else if(ch=='N'||ch=='n'){
										continue L1;
									}else{
										System.out.println("Invalid input../try again");
										continue L4;
									}
								}while(true);
							
							}else if(opBatch==2){
								
//109 Batch Student Report Page---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------							
								System.out.println(" __________________________________________________________________________________________________________________________");
								System.out.println("|                                                109 Batch Student Report                                                  |");
								System.out.println(" --------------------------------------------------------------------------------------------------------------------------");
								System.out.println();
								
								System.out.println("_______________________________________________________________________________________________________________________");
								System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n","No","Registration No","Student Name","NIC","PRF Marks","DBMS Marks","GPA");
								System.out.println("-----------------------------------------------------------------------------------------------------------------------");					
								
								
								
//Find Batch Number In Register Number---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------						
							
								int count=0;
								Student[] tempStudentObjectArray=new Student[studentObjectArray.length];
								for(int i=0;i<studentObjectArray.length-1;i++){	
									for (int j = 0; j < studentObjectArray.length-1 ; j++){							
										if(studentObjectArray[j].getName().compareTo(studentObjectArray[j+1].getName())>0)	{
											Student temp=studentObjectArray[j+1];
											studentObjectArray[j+1]=studentObjectArray[j];
											studentObjectArray[j]=temp;
										}
									}
								}

								for (int i = 0; i < studentObjectArray.length ; i++){
									String batchNumber= studentObjectArray[i].getRegNo().substring(4, 7); 
									int intBatchNumber =Integer.parseInt(batchNumber);
									

									if(intBatchNumber==109){
										System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n",i+1,studentObjectArray[i].getRegNo(),studentObjectArray[i].getName(),studentObjectArray[i].getNIC(),studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks(),searchGPA(studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks()));
										System.out.println("-----------------------------------------------------------------------------------------------------------------------");
										count++;
									}
								}
								
								L4:do{
									System.out.print("Do you want to another batch report(Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										continue L19;
									}else if(ch=='N'||ch=='n'){
										continue L1;
									}else{
										System.out.println("Invalid input../try again");
										continue L4;
									}
								}while(true);
							
							}else if(opBatch==2){
								
								
//110 Batch Student Report Page-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------								
								System.out.println(" __________________________________________________________________________________________________________________________");
								System.out.println("|                                                110 Batch Student Report                                                  |");
								System.out.println(" --------------------------------------------------------------------------------------------------------------------------");
								System.out.println();
								
								System.out.println("_______________________________________________________________________________________________________________________");
								System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n","No","Registration No","Student Name","NIC","PRF Marks","DBMS Marks","GPA");
								System.out.println("-----------------------------------------------------------------------------------------------------------------------");					
								
								
								
//Find Batch Number In Register Number---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------						
	int count=0;
								Student[] tempStudentObjectArray=new Student[studentObjectArray.length];
								for(int i=0;i<studentObjectArray.length-1;i++){	
									for (int j = 0; j < studentObjectArray.length-1 ; j++){							
										if(studentObjectArray[j].getName().compareTo(studentObjectArray[j+1].getName())>0)	{
											Student temp=studentObjectArray[j+1];
											studentObjectArray[j+1]=studentObjectArray[j];
											studentObjectArray[j]=temp;
										}
									}
								}

								for (int i = 0; i < studentObjectArray.length ; i++){
									String batchNumber= studentObjectArray[i].getRegNo().substring(4, 7); 
									int intBatchNumber =Integer.parseInt(batchNumber);
									

									if(intBatchNumber==110){
										System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n",i+1,studentObjectArray[i].getRegNo(),studentObjectArray[i].getName(),studentObjectArray[i].getNIC(),studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks(),searchGPA(studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks()));
										System.out.println("-----------------------------------------------------------------------------------------------------------------------");
										count++;
									}
								}
								
								L4:do{
									System.out.print("Do you want to another batch report(Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										continue L19;
									}else if(ch=='N'||ch=='n'){
										continue L1;
									}else{
										System.out.println("Invalid input../try again");
										continue L4;
									}
								}while(true);
							
							}else if(opBatch==2){
								
								L4:do{
									System.out.print("Do you want to another batch report(Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										continue L19;
									}else if(ch=='N'||ch=='n'){
										continue L1;
									}else{
										System.out.println("Invalid input../try again");
										continue L4;
									}
								}while(true);
							}else{
								
//Go To Home Page-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------								
								L4:do{
									System.out.print("Do you want to go to the home page(Y/N): ");
									char ch=input.next().charAt(0);
									if(ch=='Y'||ch=='y'){
										continue L1;
									}else if(ch=='N'||ch=='n'){
										continue L17;
									}else{
										System.out.println("Invalid input../try again");
										continue L17;
									}
								}while(true);
							}
							
						}while(true);
					}else if(optionReport==3){
						
//Industry Training Eligibility Report-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- 						
						System.out.println(" __________________________________________________________________________________________________________________________");
						System.out.println("|                                           Industry Training Eligibility Report                                           |");
						System.out.println(" --------------------------------------------------------------------------------------------------------------------------");
						System.out.println();
						
						System.out.println("_______________________________________________________________________________________________________________________");
						System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n","No","Registration No","Student Name","NIC","PRF Marks","DBMS Marks","GPA");
						System.out.println("-----------------------------------------------------------------------------------------------------------------------");												
						
						for(int i=0;i<studentObjectArray.length;i++){

//Search This Condition True Or False-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------								
							if(studentObjectArray[i].getPRFMarks()>50 && studentObjectArray[i].getDBMSMarks()>50 && (searchGPA(studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks()))>3.25){
								System.out.printf("%-10s %-15s %-30s %-15s %-10s %-10s %-10s\n",i+1,studentObjectArray[i].getRegNo(),studentObjectArray[i].getName(),studentObjectArray[i].getNIC(),studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks(),searchGPA(studentObjectArray[i].getPRFMarks(),studentObjectArray[i].getDBMSMarks()));
								System.out.println("-----------------------------------------------------------------------------------------------------------------------");						
							}
						}
						
						L4:do{
							
//Go To Home Page------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------						
							System.out.print("Do you want to go to the home page(Y/N): ");
							char ch=input.next().charAt(0);
							if(ch=='Y'||ch=='y'){
								continue L1;
							}else if(ch=='N'||ch=='n'){
								continue L17;
							}else{
								System.out.println("Invalid input../try again");
								continue L4;
							}
						}while(true);
						
					}else{
						L4:do{
							System.out.print("Do you want to go to the home page(Y/N): ");
							char ch=input.next().charAt(0);
							if(ch=='Y'||ch=='y'){
								continue L1;
							}else if(ch=='N'||ch=='n'){
								continue L17;
							}else{
								System.out.println("Invalid input../try again");
								continue L17;
							}
						}while(true);
					}					
				}while(true);
			}else{
				
			}
		}while(true);
    
	}
}
//End Main-----------------------------------------------------------------------------------------------------------------------------------------------   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

   
