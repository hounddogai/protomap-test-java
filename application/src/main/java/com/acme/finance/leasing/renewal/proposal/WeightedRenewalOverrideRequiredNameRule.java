package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.List;

public record WeightedRenewalOverrideRequiredNameRule(String message) implements WeightedRenewalOverrideRule {
    @Override
    public List<String> check(WeightedRenewalOverride item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
