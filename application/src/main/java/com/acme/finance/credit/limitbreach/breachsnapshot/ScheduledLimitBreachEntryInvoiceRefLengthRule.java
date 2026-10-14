package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLimitBreachEntryInvoiceRefLengthRule(int maxLength) implements ScheduledLimitBreachEntryRule {
    @Override
    public List<String> check(ScheduledLimitBreachEntry item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
