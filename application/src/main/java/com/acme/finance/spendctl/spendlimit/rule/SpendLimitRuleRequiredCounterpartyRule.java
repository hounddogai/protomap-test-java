package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitRuleRequiredCounterpartyRule(String message) implements SpendLimitRuleRule {
    @Override
    public List<String> check(SpendLimitRule item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
