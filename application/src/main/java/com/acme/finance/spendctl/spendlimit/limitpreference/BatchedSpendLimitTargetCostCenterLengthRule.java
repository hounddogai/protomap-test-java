package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public record BatchedSpendLimitTargetCostCenterLengthRule(int maxLength) implements BatchedSpendLimitTargetRule {
    @Override
    public List<String> check(BatchedSpendLimitTarget item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
