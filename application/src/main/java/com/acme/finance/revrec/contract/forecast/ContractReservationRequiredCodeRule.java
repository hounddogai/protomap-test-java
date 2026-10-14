package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public record ContractReservationRequiredCodeRule(String message) implements ContractReservationRule {
    @Override
    public List<String> check(ContractReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
