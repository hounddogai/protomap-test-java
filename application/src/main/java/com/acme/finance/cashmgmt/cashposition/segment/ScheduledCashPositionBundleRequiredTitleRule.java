package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCashPositionBundleRequiredTitleRule(String message) implements ScheduledCashPositionBundleRule {
    @Override
    public List<String> check(ScheduledCashPositionBundle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
