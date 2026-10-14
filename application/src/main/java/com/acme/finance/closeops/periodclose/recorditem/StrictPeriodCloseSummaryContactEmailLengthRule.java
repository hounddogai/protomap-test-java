package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record StrictPeriodCloseSummaryContactEmailLengthRule(int maxLength) implements StrictPeriodCloseSummaryRule {
    @Override
    public List<String> check(StrictPeriodCloseSummary item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
