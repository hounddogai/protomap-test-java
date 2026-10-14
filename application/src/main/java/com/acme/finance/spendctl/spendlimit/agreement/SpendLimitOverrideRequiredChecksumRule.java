package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitOverrideRequiredChecksumRule(String message) implements SpendLimitOverrideRule {
    @Override
    public List<String> check(SpendLimitOverride item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
