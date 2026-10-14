package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitWindowRequiredCodeRule(String message) implements WeightedSpendLimitWindowRule {
    @Override
    public List<String> check(WeightedSpendLimitWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
