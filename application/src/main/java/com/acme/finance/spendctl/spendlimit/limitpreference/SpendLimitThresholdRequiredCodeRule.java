package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitThresholdRequiredCodeRule(String message) implements SpendLimitThresholdRule {
    @Override
    public List<String> check(SpendLimitThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
