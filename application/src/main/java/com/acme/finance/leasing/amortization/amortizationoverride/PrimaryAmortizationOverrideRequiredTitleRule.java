package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAmortizationOverrideRequiredTitleRule(String message) implements PrimaryAmortizationOverrideRule {
    @Override
    public List<String> check(PrimaryAmortizationOverride item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
