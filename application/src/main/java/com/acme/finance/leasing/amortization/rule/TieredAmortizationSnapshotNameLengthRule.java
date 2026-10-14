package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public record TieredAmortizationSnapshotNameLengthRule(int maxLength) implements TieredAmortizationSnapshotRule {
    @Override
    public List<String> check(TieredAmortizationSnapshot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
