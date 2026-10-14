package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLimitBreachEntryFiscalPeriodLengthRule(int maxLength) implements ScheduledLimitBreachEntryRule {
    @Override
    public List<String> check(ScheduledLimitBreachEntry item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
