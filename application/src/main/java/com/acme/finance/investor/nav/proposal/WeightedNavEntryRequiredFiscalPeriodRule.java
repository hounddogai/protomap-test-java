package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public record WeightedNavEntryRequiredFiscalPeriodRule(String message) implements WeightedNavEntryRule {
    @Override
    public List<String> check(WeightedNavEntry item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
