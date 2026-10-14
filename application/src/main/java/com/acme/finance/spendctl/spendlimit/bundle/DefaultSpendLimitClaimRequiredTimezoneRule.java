package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitClaimRequiredTimezoneRule(String message) implements DefaultSpendLimitClaimRule {
    @Override
    public List<String> check(DefaultSpendLimitClaim item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
