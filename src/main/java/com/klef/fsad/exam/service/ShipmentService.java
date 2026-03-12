package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentService 
{

    @Autowired
    private ShipmentRepository shipmentRepository;

    // POST operation (Add Shipment)
    public Shipment addShipment(Shipment shipment)
    {
        return shipmentRepository.save(shipment);
    }

    // PUT operation (Update Shipment)
    public Shipment updateShipment(Shipment shipment)
    {
        return shipmentRepository.save(shipment);
    }

}