from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.common.keys import Keys
import time

# Chrome driver ka path
driver = webdriver.Chrome()
from selenium import webdriver
from selenium.webdriver.chrome.options import Options

chrome_options = Options()
chrome_options.add_argument("--headless")
chrome_options.add_argument("--no-sandbox")
chrome_options.add_argument("--disable-dev-shm-usage")

driver = webdriver.Chrome(options=chrome_options)

# Step 1: Google open
driver.get("https://www.google.com")


time.sleep(2)

# Step 2: Search box find karke "WhatsApp" type karo
search_box = driver.find_element(By.NAME, "q")
search_box.send_keys("WhatsApp")
search_box.send_keys(Keys.RETURN)

time.sleep(3)

# Step 3: First search result pe click (WhatsApp official site)
first_result = driver.find_element(By.CSS_SELECTOR, "h3")
first_result.click()

time.sleep(5)

# Browser band karne ke liye (optional)
driver.quit()
