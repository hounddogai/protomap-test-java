package com.acme.finance.closeops.accrual.rule;

import java.util.ArrayList;
import java.util.List;

public record DefaultAccrualRuleCodeLengthRule(int maxLength) implements DefaultAccrualRuleRule {
    @Override
    public List<String> check(DefaultAccrualRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
