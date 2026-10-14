package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public record AccrualSummaryRequiredOwnerIdRule(String message) implements AccrualSummaryRule {
    @Override
    public List<String> check(AccrualSummary item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
