package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.List;

public record StrictSpendLimitExceptionLabelLengthRule(int maxLength) implements StrictSpendLimitExceptionRule {
    @Override
    public List<String> check(StrictSpendLimitException item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
