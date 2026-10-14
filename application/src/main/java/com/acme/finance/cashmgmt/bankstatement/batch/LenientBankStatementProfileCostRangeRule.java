package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientBankStatementProfileCostRangeRule(
        double min,
        double max) implements LenientBankStatementProfileRule {
    @Override
    public List<String> check(LenientBankStatementProfile item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
