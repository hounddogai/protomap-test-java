package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationProfileRequiredFiscalPeriodRule(
        String message) implements ScheduledAllocationProfileRule {
    @Override
    public List<String> check(ScheduledAllocationProfile item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
