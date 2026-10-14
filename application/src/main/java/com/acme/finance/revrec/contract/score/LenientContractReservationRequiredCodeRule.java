package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record LenientContractReservationRequiredCodeRule(String message) implements LenientContractReservationRule {
    @Override
    public List<String> check(LenientContractReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
