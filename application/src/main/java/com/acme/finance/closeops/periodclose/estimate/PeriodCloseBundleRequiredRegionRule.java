package com.acme.finance.closeops.periodclose.estimate;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseBundleRequiredRegionRule(String message) implements PeriodCloseBundleRule {
    @Override
    public List<String> check(PeriodCloseBundle item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
