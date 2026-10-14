package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record WeightedCapitalCallTierRequiredLabelRule(String message) implements WeightedCapitalCallTierRule {
    @Override
    public List<String> check(WeightedCapitalCallTier item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
