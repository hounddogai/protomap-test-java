package com.acme.finance.investor.allocation.entry;

import java.util.ArrayList;
import java.util.List;

public record AllocationBaselineRequiredFiscalPeriodRule(String message) implements AllocationBaselineRule {
    @Override
    public List<String> check(AllocationBaseline item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
