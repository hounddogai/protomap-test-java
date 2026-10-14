package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAmortizationCycleRequiredTitleRule(String message) implements PrimaryAmortizationCycleRule {
    @Override
    public List<String> check(PrimaryAmortizationCycle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
