def call(){
   timout(time: 1, unit: "MINUTES"){
     waitForQualityGate abortPipeline: false
 }
}
