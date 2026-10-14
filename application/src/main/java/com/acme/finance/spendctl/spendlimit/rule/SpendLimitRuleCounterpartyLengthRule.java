package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitRuleCounterpartyLengthRule(int maxLength) implements SpendLimitRuleRule {
    @Override
    public List<String> check(SpendLimitRule item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
