package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveContractReservationRequiredCodeRule(String message) implements AdaptiveContractReservationRule {
    @Override
    public List<String> check(AdaptiveContractReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
