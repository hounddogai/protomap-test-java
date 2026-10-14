package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitWindowSourceLengthRule(int maxLength) implements SpendLimitWindowRule {
    @Override
    public List<String> check(SpendLimitWindow item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
