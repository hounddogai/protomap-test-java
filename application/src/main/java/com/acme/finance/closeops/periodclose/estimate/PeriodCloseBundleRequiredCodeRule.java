package com.acme.finance.closeops.periodclose.estimate;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseBundleRequiredCodeRule(String message) implements PeriodCloseBundleRule {
    @Override
    public List<String> check(PeriodCloseBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
