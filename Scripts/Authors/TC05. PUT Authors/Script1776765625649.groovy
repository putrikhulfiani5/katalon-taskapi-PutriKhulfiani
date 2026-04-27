import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

def request = 200
def response = WS.sendRequest(findTestObject('Authors/3. PUT Authors'))

KeywordUtil.logInfo(response.getResponseText())

//Verify Status Code
WS.verifyResponseStatusCode(response, 200, FailureHandling.STOP_ON_FAILURE)

//Verify Data Update
WS.verifyElementPropertyValue(response, 'id', id, FailureHandling.STOP_ON_FAILURE)

WS.verifyElementPropertyValue(response, 'idBook', idBook, FailureHandling.STOP_ON_FAILURE)

WS.verifyElementPropertyValue(response, 'firstName', firstName, FailureHandling.STOP_ON_FAILURE)

WS.verifyElementPropertyValue(response, 'lastName', lastName, FailureHandling.STOP_ON_FAILURE)
