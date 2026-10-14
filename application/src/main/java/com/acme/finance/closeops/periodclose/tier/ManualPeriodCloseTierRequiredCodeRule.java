package com.acme.finance.closeops.periodclose.tier;

import java.util.ArrayList;
import java.util.List;

public record ManualPeriodCloseTierRequiredCodeRule(String message) implements ManualPeriodCloseTierRule {
    @Override
    public List<String> check(ManualPeriodCloseTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
