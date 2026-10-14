package com.acme.finance.spendctl.spendlimit.profile;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitProfileRequiredCodeRule(String message) implements SpendLimitProfileRule {
    @Override
    public List<String> check(SpendLimitProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
