package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record WeightedCapitalCallTierRequiredCodeRule(String message) implements WeightedCapitalCallTierRule {
    @Override
    public List<String> check(WeightedCapitalCallTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
