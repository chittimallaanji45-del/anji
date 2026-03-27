package doArthmaticCalculation.services;

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
// --- <<IS-END-IMPORTS>> ---

public final class java

{
	// ---( internal utility methods )---

	final static java _instance = new java();

	static java _newInstance() { return new java(); }

	static java _cast(Object o) { return (java)o; }

	// ---( server methods )---




	public static final void arithmeticCalculation (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(arithmeticCalculation)>> ---
		// @sigtype java 3.5
		// [i] field:0:required num1
		// [i] field:0:required num2
		// [i] field:0:required operator
		// [o] field:0:required result
		IDataCursor pipelineCursor = pipeline.getCursor();
		
		// Read input values
		String num1Str = IDataUtil.getString(pipelineCursor, "num1");
		String num2Str = IDataUtil.getString(pipelineCursor, "num2");
		String operator = IDataUtil.getString(pipelineCursor, "operator");
		
		String result = "";
		
		try {
		    // Convert string inputs to numbers
		    double num1 = Double.parseDouble(num1Str);
		    double num2 = Double.parseDouble(num2Str);
		    double output = 0;
		
		    // Perform arithmetic operation
		    switch (operator) {
		        case "+":
		            output = num1 + num2;
		            break;
		        case "-":
		            output = num1 - num2;
		            break;
		        case "*":
		            output = num1 * num2;
		            break;
		        case "/":
		            if (num2 == 0)
		                throw new ServiceException("Division by zero not allowed");
		            output = num1 / num2;
		            break;
		        case "%":
		            output = num1 % num2;
		            break;
		        default:
		            throw new ServiceException("Invalid operator. Use +, -, *, /, or %");
		    }
		
		    // Convert result back to String
		    result = String.valueOf(output);
		
		} catch (NumberFormatException e) {
		    throw new ServiceException("Invalid number format: " + e.getMessage());
		}
		
		// Put the result back into the pipeline
		IDataUtil.put(pipelineCursor, "result", result);
		
		// Close the cursor
		pipelineCursor.destroy();
		// --- <<IS-END>> ---

                
	}
}

