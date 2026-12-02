package edu.monmouth.hw3;

public class HW3Constants {

	private HW3Constants() {

	}

	// data
	public static final int REQUIREDARGS = 2;
	public static final int PROPERTIESFILEARG = 0;
	public static final int DATAFILEARG = 1;

	// System.exit() logic
	public static final int BADARGS = 1;
	public static final int BADREDIRECT = 2;
	public static final int BADPROPERTIESFILE = 3;
	public static final int MISSINGPROPERTY = 4;
	public static final int BADDATAFILE = 5;

	// Files
	public static final String LOGFILEPROPERTY = "LogFileName";
	public static final String KEYVALUEDELIMITERPROPERTY = "KeyValueDelimiter";
	public static final String FIELDDELIMITERPROPERTY = "FieldDelimiter";

	// Parsing
	public static final int REQUIREDPARTS = 2;
	public static final int OWNERPART = 0;
	public static final int VEHICLEPART = 1;
	public static final int OWNERFIELDS = 2;
	public static final int NAMEFIELD = 0;
	public static final int YEARFIELD = 1;
	public static final int VEHICLEFIELDS = 3;
	public static final int TYPEFIELD = 0;
	public static final int POWERFIELD = 1;
	public static final int SIZEFIELD = 2;
	public static final int KEEPEMPTYFIELDS = -1;
	public static final String CARTYPE = "c";
	public static final String BOATTYPE = "b";

}
