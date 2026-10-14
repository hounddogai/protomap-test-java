package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.List;

public record StrictAccrualSummaryRequiredCodeRule(String message) implements StrictAccrualSummaryRule {
    @Override
    public List<String> check(StrictAccrualSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
