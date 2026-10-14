package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public record TieredSpendLimitRuleRequiredDescriptionRule(String message) implements TieredSpendLimitRuleRule {
    @Override
    public List<String> check(TieredSpendLimitRule item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
