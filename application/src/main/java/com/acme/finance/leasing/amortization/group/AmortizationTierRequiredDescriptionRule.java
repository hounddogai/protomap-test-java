package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public record AmortizationTierRequiredDescriptionRule(String message) implements AmortizationTierRule {
    @Override
    public List<String> check(AmortizationTier item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
