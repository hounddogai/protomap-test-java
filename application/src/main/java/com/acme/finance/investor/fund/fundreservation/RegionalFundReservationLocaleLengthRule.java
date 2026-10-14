package com.acme.finance.investor.fund.fundreservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalFundReservationLocaleLengthRule(int maxLength) implements RegionalFundReservationRule {
    @Override
    public List<String> check(RegionalFundReservation item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
