package com.skillyheads.j3basics;

import org.springframework.web.bind.annotation.*;

@RestController
public class ShipmentController {
    String[] types = new String[10];
    ShipmentController(){
        types[0] = "Gold";
        types[1] = "Documents";
        types[2] = "Electronics";
        types[3] = "Arms";
        types[4] = "Cloths";
        types[5] = "Wood";
        types[6] = "Vegies";
        types[7] = "LiveStock";
        types[8] = "Inflamables";
        types[9] = "Automotives";
    }
    @PostMapping("/shipment")
    public String processShipmentData(@RequestParam int id,
                                      @RequestParam String type,
                                      @RequestParam double weight,
                                      @RequestParam String senderName,
                                      @RequestParam String senderAddress,
                                      @RequestParam String receiverName,
                                      @RequestParam String receiverAddress){
        return "Success";
    }
    @PostMapping("/shipmentBlock")
    public String processShipment(@RequestBody Shipment product){
        return "Success";
    }

    @PostMapping("/safetyCheck")
    public String isSafe(@RequestBody Shipment product){
        if(checkSafety(product)) {
            return "Accepted";
        }else {
            return "Rejected";
        }
    }

    @PostMapping("/isValidType")
    public String isValidType(@RequestBody Shipment product){
        String type = product.type;
       /* int i = 0;
        while(i<=9) {
            if (types[i].equals(type)) {
                return "Accepted";
            }
            i++;
        }*/

        for(int i = 0; i<=9; i++) {
            if (types[i].equals(type)) {
                return "Accepted";
            }
        }
        return "Rejected";
    }

    private boolean checkSafety(Shipment shipment){
        if(shipment.type.equals("Gold")){
            if(shipment.weight < 10){
                return true;
            }
            return false;
        }else if(shipment.type.equals("Document")){
            if(shipment.weight < 1){
                return true;
            }
            return false;
        }if(shipment.type.equals("Electronics")){
            if(shipment.weight < 5){
                return true;
            }
            return false;
        }
        return false;
    }


    @PostMapping("/weights")
    public String processWeights(double[] weights){
        String[] types = new String[]{"Electronics","Metals"};
        return "processed";
    }



}
