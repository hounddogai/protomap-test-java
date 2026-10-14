package com.acme.finance.spendctl.spendlimit.profile;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitRequestRequiredCodeRule(String message) implements SpendLimitRequestRule {
    @Override
    public List<String> check(SpendLimitRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
