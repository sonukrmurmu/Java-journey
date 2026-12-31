String s = "42";

int i = Integer.parseInt(args[0]);
float f = Float.parseFloat("3.5");
double d = Double.parseDouble("9.75");
long l = Long.parseLong("123456789012");
boolean b = Boolean.parseBoolean("true");
char c = "Z".charAt(0);


byte bMax   = Byte.MAX_VALUE;       // 127 and MIN
short sMax  = Short.MAX_VALUE;      // 32767
char cMax   = Character.MAX_VALUE;  // '\uFFFF' (65535 as int)
int iMax    = Integer.MAX_VALUE;    // 2147483647
long lMax   = Long.MAX_VALUE;       // 9223372036854775807L
float fMax  = Float.MAX_VALUE;      // 3.4028235E38f
double dMax = Double.MAX_VALUE;     // 1.7976931348623157E308


#include <limits.h>
#include <float.h>

signed char scMax = SCHAR_MAX;
unsigned char ucMax = UCHAR_MAX;
char cMax = CHAR_MAX;
short sMax = SHRT_MAX;
unsigned short usMax = USHRT_MAX;
int iMax = INT_MAX;
unsigned int uiMax = UINT_MAX;
long lMax = LONG_MAX;
long long llMax = LLONG_MAX;
unsigned long long ullMax = ULLONG_MAX;
float fMax = FLT_MAX;
double dMax = DBL_MAX;
long double ldMax = LDBL_MAX;

