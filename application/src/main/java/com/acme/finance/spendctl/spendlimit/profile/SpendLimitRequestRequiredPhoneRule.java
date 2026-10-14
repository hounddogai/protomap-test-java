package com.acme.finance.spendctl.spendlimit.profile;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitRequestRequiredPhoneRule(String message) implements SpendLimitRequestRule {
    @Override
    public List<String> check(SpendLimitRequest item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
