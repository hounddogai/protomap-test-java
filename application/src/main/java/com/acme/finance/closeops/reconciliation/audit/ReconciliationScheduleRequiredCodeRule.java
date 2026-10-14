package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationScheduleRequiredCodeRule(String message) implements ReconciliationScheduleRule {
    @Override
    public List<String> check(ReconciliationSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
