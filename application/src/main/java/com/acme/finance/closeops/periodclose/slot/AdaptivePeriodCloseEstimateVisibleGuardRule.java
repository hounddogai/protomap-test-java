package com.acme.finance.closeops.periodclose.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePeriodCloseEstimateVisibleGuardRule(int limit) implements AdaptivePeriodCloseEstimateRule {
    @Override
    public List<String> check(AdaptivePeriodCloseEstimate item) {
        if (item.isVisible() && item.getWindowDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("window days %s exceeds %s while visible", item.getWindowDays(), limit)));
        }
        return new ArrayList<>();
    }
}
