package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseTemplateVisibleGuardRule(int limit) implements PeriodCloseTemplateRule {
    @Override
    public List<String> check(PeriodCloseTemplate item) {
        if (item.isVisible() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while visible", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
