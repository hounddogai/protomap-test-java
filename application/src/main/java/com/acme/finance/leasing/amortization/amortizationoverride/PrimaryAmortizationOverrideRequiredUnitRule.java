package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAmortizationOverrideRequiredUnitRule(String message) implements PrimaryAmortizationOverrideRule {
    @Override
    public List<String> check(PrimaryAmortizationOverride item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
