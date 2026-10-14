package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitRequestCodeLengthRule(int maxLength) implements GlobalSpendLimitRequestRule {
    @Override
    public List<String> check(GlobalSpendLimitRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
