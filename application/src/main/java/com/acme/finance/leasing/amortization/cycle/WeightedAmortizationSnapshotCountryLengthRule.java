package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationSnapshotCountryLengthRule(int maxLength) implements WeightedAmortizationSnapshotRule {
    @Override
    public List<String> check(WeightedAmortizationSnapshot item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
