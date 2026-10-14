package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public record LegacySpendLimitWindowCurrencyLengthRule(int maxLength) implements LegacySpendLimitWindowRule {
    @Override
    public List<String> check(LegacySpendLimitWindow item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
