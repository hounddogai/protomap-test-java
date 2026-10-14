package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCashPositionBundleRequiredChecksumRule(
        String message) implements ScheduledCashPositionBundleRule {
    @Override
    public List<String> check(ScheduledCashPositionBundle item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
