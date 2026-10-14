package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedFundReservationTitleLengthRule(int maxLength) implements WeightedFundReservationRule {
    @Override
    public List<String> check(WeightedFundReservation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
