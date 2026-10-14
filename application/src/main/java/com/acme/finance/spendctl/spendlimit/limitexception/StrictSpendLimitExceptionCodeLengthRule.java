package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.List;

public record StrictSpendLimitExceptionCodeLengthRule(int maxLength) implements StrictSpendLimitExceptionRule {
    @Override
    public List<String> check(StrictSpendLimitException item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
