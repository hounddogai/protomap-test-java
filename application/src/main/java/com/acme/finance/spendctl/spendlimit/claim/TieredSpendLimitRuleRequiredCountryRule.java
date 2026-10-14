package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public record TieredSpendLimitRuleRequiredCountryRule(String message) implements TieredSpendLimitRuleRule {
    @Override
    public List<String> check(TieredSpendLimitRule item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
