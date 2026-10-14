package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationSnapshotNameLengthRule(int maxLength) implements WeightedAmortizationSnapshotRule {
    @Override
    public List<String> check(WeightedAmortizationSnapshot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
