package com.acme.finance.closeops.periodclose.tier;

import java.util.ArrayList;
import java.util.List;

public record ManualPeriodCloseTierRequiredNameRule(String message) implements ManualPeriodCloseTierRule {
    @Override
    public List<String> check(ManualPeriodCloseTier item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
