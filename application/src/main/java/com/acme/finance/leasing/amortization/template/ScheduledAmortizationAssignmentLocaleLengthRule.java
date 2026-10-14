package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAmortizationAssignmentLocaleLengthRule(
        int maxLength) implements ScheduledAmortizationAssignmentRule {
    @Override
    public List<String> check(ScheduledAmortizationAssignment item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
