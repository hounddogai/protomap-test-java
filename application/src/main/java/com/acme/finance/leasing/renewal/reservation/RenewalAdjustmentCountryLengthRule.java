package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public record RenewalAdjustmentCountryLengthRule(int maxLength) implements RenewalAdjustmentRule {
    @Override
    public List<String> check(RenewalAdjustment item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
