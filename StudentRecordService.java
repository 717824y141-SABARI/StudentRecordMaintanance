package com.wipro.srms.service;
import java.util.ArrayList;
import com.wipro.srms.util.*;
import com.wipro.srms.entity.*;
public class StudentRecordService {
	private ArrayList<Student>students;
	private ArrayList<AcademicRecord>academicRecords;
    private ArrayList<AttendanceRecord>attendanceRecords;
	public StudentRecordService(ArrayList<Student>students,ArrayList<AcademicRecord>academicRecords,ArrayList<AttendanceRecord>attendanceRecords) {
		this.students=students;
		this.academicRecords=academicRecords;
		this.attendanceRecords=attendanceRecords;
	}
	public boolean validateStudent(String studentId) throws InvalidStudentException{
		for(Student s : students) {
			if(s.getStudentId().equals(studentId)) {
				
				return true;
			}
		}
		throw new InvalidStudentException("Student ID not found");
	}
	
	public void addAcademicRecord(AcademicRecord record) throws DuplicateRecordException,InvalidStudentException{
			if(!validateStudent(record.getStudentId())) {
				throw new InvalidStudentException("Invalid Student");
			}
			for(AcademicRecord ar : academicRecords) {
				if(ar.getStudentId().equals(record.getStudentId())&&
				   ar.getSemester()==record.getSemester()&&
				   ar.getSubjectCode().equals(record.getSubjectCode())) {
					throw new DuplicateRecordException("Duplicate Record Cannot Be Inserted");
				}
			}
				 academicRecords.add(record);
				 System.out.println("Record Inserted Successfully");	
	}
	public void updateAcademicMarks(String recordId,double newInternalMarks,double newExternalMarks) throws RecordNotFoundException{
		boolean found = false;
		for(AcademicRecord ar : academicRecords) {
			if(ar.getRecordId().equals(recordId)) {
				ar.setInternalMarks(newInternalMarks);
				ar.setExternalMarks(newExternalMarks);
				ar.setTotalMarks(newInternalMarks+newExternalMarks);
				found = true;
				break;
			}
		}
		
		if(!found)
		throw new RecordNotFoundException("Record Not Found");
		System.out.println("Updated Successfully");
	}
	public void addOrUpdateAttendance(AttendanceRecord newRecord) throws InvalidStudentException{
		if(!validateStudent(newRecord.getStudentId())) {
			throw new InvalidStudentException("Student Id Not Found");
		}
		boolean found = false;
		for(AttendanceRecord ar : attendanceRecords) {
			if(ar.getStudentId().equals(newRecord.getStudentId())&&
			   ar.getSemester()== newRecord.getSemester()&&
			   ar.getSubjectCode().equals(newRecord.getSubjectCode())) {
				ar.setTotalClasses(newRecord.getTotalClasses());
				ar.setAttendedClasses(newRecord.getAttendedClasses());
				found = true;
				break;
			}
		}
			if(!found) {
				attendanceRecords.add(newRecord);
				System.out.println("New Record Added Successfully");
			}
			else
		        System.out.println("Updated Successfully");
	}
	public double calculateAttendancePercentage(String studentId,int semester)throws RecordNotFoundException,InvalidStudentException{
		if(!validateStudent(studentId)) {
			throw new InvalidStudentException("Student Id Not Found");
		}
		int totalClasses=0;
		int attendedClasses=0;
		boolean found=false;
		for(AttendanceRecord ar : attendanceRecords) {
			if(ar.getStudentId().equals(studentId)&&
			   ar.getSemester()== semester) {
				totalClasses+=ar.getTotalClasses();
				attendedClasses+=ar.getAttendedClasses();
				found=true;
			}
	}
		if(!found)throw new RecordNotFoundException("Student Record Not Found");
		double percentage = ((double)attendedClasses/totalClasses)*100;
		return percentage;
	}
	public double calculateSemesterAverage(String studentId,int semester) throws RecordNotFoundException,InvalidStudentException{
		if(!validateStudent(studentId)) {
			throw new InvalidStudentException("Student Id Not Found");
		}
		double totalMarks = 0,count=0;
		boolean found=false;
		for(AcademicRecord ar : academicRecords) {
			if(ar.getStudentId().equals(studentId)&&
			   ar.getSemester()== semester) {
			totalMarks+=ar.getTotalMarks();
			count++;
			found=true;
			}
		}
		if(!found)throw new RecordNotFoundException("Student Record Not Found");
		double average = totalMarks/count;
		return average;
	}
	public String generateStudentSummary(String studentId,int semester) throws InvalidStudentException,RecordNotFoundException{
		if(!validateStudent(studentId)) {
			throw new InvalidStudentException("Student Id Not Found");
		}
		double attendancePercentage = calculateAttendancePercentage(studentId,semester);
		double semesterAverage = calculateSemesterAverage(studentId,semester);
		Student st = null;
		for(Student s : students) {
			if(s.getStudentId().equals(studentId)) {
				st = s;
				break;
			}
		}
		String report =    "STUDENT'S NAME :"+st.getName()+
				           "\nPROGRAM        :"+st.getProgram()+
				           "\nSEMESTER       :"+semester+
				           "\nAVERAGE MARKS  :"+semesterAverage+
				           "\nATTENDANCE     :"+attendancePercentage+"%";
		return report;
	}
}

