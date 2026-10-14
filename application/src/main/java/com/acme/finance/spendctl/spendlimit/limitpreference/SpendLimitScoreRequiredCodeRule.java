package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitScoreRequiredCodeRule(String message) implements SpendLimitScoreRule {
    @Override
    public List<String> check(SpendLimitScore item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
