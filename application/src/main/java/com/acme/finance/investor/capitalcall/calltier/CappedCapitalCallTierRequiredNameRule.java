package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.List;

public record CappedCapitalCallTierRequiredNameRule(String message) implements CappedCapitalCallTierRule {
    @Override
    public List<String> check(CappedCapitalCallTier item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
