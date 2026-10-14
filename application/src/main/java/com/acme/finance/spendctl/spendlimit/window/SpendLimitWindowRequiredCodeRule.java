package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitWindowRequiredCodeRule(String message) implements SpendLimitWindowRule {
    @Override
    public List<String> check(SpendLimitWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
