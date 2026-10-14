package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitGroupCodeLengthRule(int maxLength) implements GlobalSpendLimitGroupRule {
    @Override
    public List<String> check(GlobalSpendLimitGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
