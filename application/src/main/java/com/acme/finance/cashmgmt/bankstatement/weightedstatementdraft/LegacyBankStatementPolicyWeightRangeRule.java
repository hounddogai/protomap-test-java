package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public record LegacyBankStatementPolicyWeightRangeRule(
        double min,
        double max) implements LegacyBankStatementPolicyRule {
    @Override
    public List<String> check(LegacyBankStatementPolicy item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
