package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedFundReservationCodeLengthRule(int maxLength) implements WeightedFundReservationRule {
    @Override
    public List<String> check(WeightedFundReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
