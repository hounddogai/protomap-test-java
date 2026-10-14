package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAmortizationAssignmentCodeLengthRule(
        int maxLength) implements ScheduledAmortizationAssignmentRule {
    @Override
    public List<String> check(ScheduledAmortizationAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
