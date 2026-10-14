package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallTierRequiredCostCenterRule(String message) implements CapitalCallTierRule {
    @Override
    public List<String> check(CapitalCallTier item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
