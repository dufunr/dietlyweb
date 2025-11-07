library(plumber)

pr <- plumb("api.R")   # only define endpoints in api.R
pr$run(host="0.0.0.0", port=8000)  # host=0.0.0.0 makes it accessible from React
