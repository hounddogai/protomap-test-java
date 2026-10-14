package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitLedgerQuantityRangeRule(int min, int max) implements SpendLimitLedgerRule {
    @Override
    public List<String> check(SpendLimitLedger item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
