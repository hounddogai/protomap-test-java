package com.acme.finance.investor.nav.draft;

import java.util.ArrayList;
import java.util.List;

public record ScheduledNavAdjustmentRequiredEntityCodeRule(String message) implements ScheduledNavAdjustmentRule {
    @Override
    public List<String> check(ScheduledNavAdjustment item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
