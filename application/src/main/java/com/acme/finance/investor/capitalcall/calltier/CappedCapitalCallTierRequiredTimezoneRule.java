package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.List;

public record CappedCapitalCallTierRequiredTimezoneRule(String message) implements CappedCapitalCallTierRule {
    @Override
    public List<String> check(CappedCapitalCallTier item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
