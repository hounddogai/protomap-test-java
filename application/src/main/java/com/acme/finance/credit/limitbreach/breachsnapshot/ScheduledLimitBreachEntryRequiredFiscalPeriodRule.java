package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLimitBreachEntryRequiredFiscalPeriodRule(
        String message) implements ScheduledLimitBreachEntryRule {
    @Override
    public List<String> check(ScheduledLimitBreachEntry item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
