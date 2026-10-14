package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationBundlePinnedGuardRule(int limit) implements PerformanceObligationBundleRule {
    @Override
    public List<String> check(PerformanceObligationBundle item) {
        if (item.isPinned() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while pinned", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
