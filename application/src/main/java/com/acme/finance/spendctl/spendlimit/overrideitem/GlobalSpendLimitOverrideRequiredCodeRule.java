package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitOverrideRequiredCodeRule(String message) implements GlobalSpendLimitOverrideRule {
    @Override
    public List<String> check(GlobalSpendLimitOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
