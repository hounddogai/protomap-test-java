package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseSummaryRequiredOwnerIdRule(String message) implements PeriodCloseSummaryRule {
    @Override
    public List<String> check(PeriodCloseSummary item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
