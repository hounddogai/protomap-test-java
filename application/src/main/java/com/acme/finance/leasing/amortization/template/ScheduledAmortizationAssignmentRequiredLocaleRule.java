package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAmortizationAssignmentRequiredLocaleRule(
        String message) implements ScheduledAmortizationAssignmentRule {
    @Override
    public List<String> check(ScheduledAmortizationAssignment item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
