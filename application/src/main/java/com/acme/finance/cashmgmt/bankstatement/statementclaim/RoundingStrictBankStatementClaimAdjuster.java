package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictBankStatementClaimAdjuster(double step) implements StrictBankStatementClaimStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictBankStatementClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
