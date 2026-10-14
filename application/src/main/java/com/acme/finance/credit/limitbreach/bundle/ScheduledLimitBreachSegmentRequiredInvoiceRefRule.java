package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLimitBreachSegmentRequiredInvoiceRefRule(
        String message) implements ScheduledLimitBreachSegmentRule {
    @Override
    public List<String> check(ScheduledLimitBreachSegment item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
