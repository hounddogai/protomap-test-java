package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public record AttestationReservationRequiredCodeRule(String message) implements AttestationReservationRule {
    @Override
    public List<String> check(AttestationReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
