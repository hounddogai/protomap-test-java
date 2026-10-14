package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitRequestRequiredNameRule(String message) implements GlobalSpendLimitRequestRule {
    @Override
    public List<String> check(GlobalSpendLimitRequest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
