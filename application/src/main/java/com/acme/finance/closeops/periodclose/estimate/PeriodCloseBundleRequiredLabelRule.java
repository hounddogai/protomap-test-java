package com.acme.finance.closeops.periodclose.estimate;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseBundleRequiredLabelRule(String message) implements PeriodCloseBundleRule {
    @Override
    public List<String> check(PeriodCloseBundle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
