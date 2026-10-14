package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedFundReservationRequiredTitleRule(String message) implements WeightedFundReservationRule {
    @Override
    public List<String> check(WeightedFundReservation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
