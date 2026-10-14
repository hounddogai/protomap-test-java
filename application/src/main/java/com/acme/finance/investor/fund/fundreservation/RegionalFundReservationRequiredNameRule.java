package com.acme.finance.investor.fund.fundreservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalFundReservationRequiredNameRule(String message) implements RegionalFundReservationRule {
    @Override
    public List<String> check(RegionalFundReservation item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
