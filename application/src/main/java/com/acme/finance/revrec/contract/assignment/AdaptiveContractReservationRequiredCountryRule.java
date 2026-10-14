package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveContractReservationRequiredCountryRule(
        String message) implements AdaptiveContractReservationRule {
    @Override
    public List<String> check(AdaptiveContractReservation item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
