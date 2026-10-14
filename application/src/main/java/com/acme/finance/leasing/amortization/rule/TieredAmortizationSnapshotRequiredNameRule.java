package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public record TieredAmortizationSnapshotRequiredNameRule(String message) implements TieredAmortizationSnapshotRule {
    @Override
    public List<String> check(TieredAmortizationSnapshot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
