package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitTargetRequiredLabelRule(String message) implements SpendLimitTargetRule {
    @Override
    public List<String> check(SpendLimitTarget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
