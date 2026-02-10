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
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import groovy.json.JsonSlurper as JsonSlurper

response = WS.sendRequest(findTestObject('API/Get All Posts'))

// Check Status code = 200
WS.verifyResponseStatusCode(response, 200)

// Check ResonseTime < 2000
def ResonseTime = response.getElapsedTime()

WS.verifyLessThan(ResonseTime, 2000)

def ResponseText = response.getResponseText( )// returns the response body as a String
    
def jsonslurper = new JsonSlurper()

def jsonResponse = jsonslurper.parseText(ResponseText) // Convert a JSON String into a Groovy object (List or Map) so we can read and validate it.
    

// Check Each user has :Id,UserId,Title and Body

//Check that Response is an array
assert jsonResponse instanceof List : 'Response is NOT an array'


for (element in jsonResponse) {
assert jsonResponse.id != null : 'Response doesn\'t contain id '  //assert condition : "Optional failure message"//

assert jsonResponse.title != null : 'Response doesn\'t contain title'

assert jsonResponse.body != null : 'Response doesn\'t contain body'}

