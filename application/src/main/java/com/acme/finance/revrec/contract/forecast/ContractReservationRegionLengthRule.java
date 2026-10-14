package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public record ContractReservationRegionLengthRule(int maxLength) implements ContractReservationRule {
    @Override
    public List<String> check(ContractReservation item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
