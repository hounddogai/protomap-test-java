package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public record BatchedSpendLimitTargetTitleLengthRule(int maxLength) implements BatchedSpendLimitTargetRule {
    @Override
    public List<String> check(BatchedSpendLimitTarget item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
