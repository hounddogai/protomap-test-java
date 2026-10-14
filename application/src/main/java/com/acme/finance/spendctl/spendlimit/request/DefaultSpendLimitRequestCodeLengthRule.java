package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitRequestCodeLengthRule(int maxLength) implements DefaultSpendLimitRequestRule {
    @Override
    public List<String> check(DefaultSpendLimitRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
