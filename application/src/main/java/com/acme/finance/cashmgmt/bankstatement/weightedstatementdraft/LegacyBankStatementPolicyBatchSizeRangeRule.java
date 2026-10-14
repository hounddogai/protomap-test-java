package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public record LegacyBankStatementPolicyBatchSizeRangeRule(int min, int max) implements LegacyBankStatementPolicyRule {
    @Override
    public List<String> check(LegacyBankStatementPolicy item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
