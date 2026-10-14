package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public record LegacySpendLimitWindowRequiredNameRule(String message) implements LegacySpendLimitWindowRule {
    @Override
    public List<String> check(LegacySpendLimitWindow item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
