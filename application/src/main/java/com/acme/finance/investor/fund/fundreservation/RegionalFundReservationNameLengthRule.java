package com.acme.finance.investor.fund.fundreservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalFundReservationNameLengthRule(int maxLength) implements RegionalFundReservationRule {
    @Override
    public List<String> check(RegionalFundReservation item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
