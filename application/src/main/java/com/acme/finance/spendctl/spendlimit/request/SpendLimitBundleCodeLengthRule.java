package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitBundleCodeLengthRule(int maxLength) implements SpendLimitBundleRule {
    @Override
    public List<String> check(SpendLimitBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
