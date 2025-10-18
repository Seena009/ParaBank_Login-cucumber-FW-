package Para_Bank;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\srini\\eclipse-workspace\\ParaBank_Automation\\src\\test\\resources\\Feature_File"
      , glue = "Para_Bank"
	  , plugin = {"pretty", "html:C:\\Users\\srini\\eclipse-workspace\\ParaBank_Automation\\target\\repor\\html"}
	  , tags =  "@Login" 	
		
		)





public class ParaBank_RunnerFile {

}
