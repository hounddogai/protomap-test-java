package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.Map;

public record NameStrictBankStatementClaimAdjuster(
        Map<String, Double> factors) implements StrictBankStatementClaimStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StrictBankStatementClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
