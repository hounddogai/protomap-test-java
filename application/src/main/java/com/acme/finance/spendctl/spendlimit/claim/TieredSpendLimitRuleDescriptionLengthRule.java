package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public record TieredSpendLimitRuleDescriptionLengthRule(int maxLength) implements TieredSpendLimitRuleRule {
    @Override
    public List<String> check(TieredSpendLimitRule item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
