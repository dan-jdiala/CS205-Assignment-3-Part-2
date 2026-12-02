package edu.monmouth.owner;

public class Owner {

	private String name;
	private int yearOfBirth;
	
	public Owner(String name, int yearOfBirth) throws OwnerException {
		setName(name);
		setYearOfBirth(yearOfBirth);
	}
	
	public void setName(String name) throws OwnerException {
		
		if (name == null || name.isEmpty()) {
			throw new OwnerException("Please either enter something or a valid name with characters");
		}
		
		this.name = name;
	}
	
	public String getName() {
		return this.name;
	}
	
	public void setYearOfBirth(int year) throws OwnerException {
		
		if (year < OwnerConstants.MINYEAROFBIRTH) {
			throw new OwnerException("Please enter a valid birth year (the year 1000 or later).");
		}
		
		this.yearOfBirth = year;
	}
	
	public int getYearOfBirth() {
		return this.yearOfBirth;
	}
	
	@Override
	public boolean equals(Object otherObject) {
		
		if (otherObject == null) {
			return false;
		}
		
		if (this.getClass() != otherObject.getClass()) {
			return false;
		}
		
		if (this == otherObject) {
			return true;
		}
		
		Owner otherCard = (Owner) otherObject;
		return this.name.equals(otherCard.getName()) && this.yearOfBirth == otherCard.getYearOfBirth();
		
	}
	
	@Override
	public int hashCode() {
		int result = name.hashCode();
		result = 31 * result + yearOfBirth;
		return result;
	}
	
	@Override
	public String toString() {
		return "Name: " + getName() + "| Year Of Birth: " + getYearOfBirth();
	}
	
}
