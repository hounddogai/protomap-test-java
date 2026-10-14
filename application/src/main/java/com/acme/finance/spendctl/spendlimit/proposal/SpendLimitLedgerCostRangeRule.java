package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitLedgerCostRangeRule(double min, double max) implements SpendLimitLedgerRule {
    @Override
    public List<String> check(SpendLimitLedger item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
