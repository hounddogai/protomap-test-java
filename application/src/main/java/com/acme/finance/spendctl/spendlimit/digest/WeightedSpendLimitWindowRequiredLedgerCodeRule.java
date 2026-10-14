package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitWindowRequiredLedgerCodeRule(String message) implements WeightedSpendLimitWindowRule {
    @Override
    public List<String> check(WeightedSpendLimitWindow item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
