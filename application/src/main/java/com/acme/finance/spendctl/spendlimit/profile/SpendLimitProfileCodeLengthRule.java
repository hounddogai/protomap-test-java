package com.acme.finance.spendctl.spendlimit.profile;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitProfileCodeLengthRule(int maxLength) implements SpendLimitProfileRule {
    @Override
    public List<String> check(SpendLimitProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
