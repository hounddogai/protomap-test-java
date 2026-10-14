package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCashPositionBundleTitleLengthRule(int maxLength) implements ScheduledCashPositionBundleRule {
    @Override
    public List<String> check(ScheduledCashPositionBundle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
