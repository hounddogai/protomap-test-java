package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.List;

public record WeightedRenewalOverrideRequiredCodeRule(String message) implements WeightedRenewalOverrideRule {
    @Override
    public List<String> check(WeightedRenewalOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
