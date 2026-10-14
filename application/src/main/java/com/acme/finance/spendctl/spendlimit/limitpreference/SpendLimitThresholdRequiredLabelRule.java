package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitThresholdRequiredLabelRule(String message) implements SpendLimitThresholdRule {
    @Override
    public List<String> check(SpendLimitThreshold item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
