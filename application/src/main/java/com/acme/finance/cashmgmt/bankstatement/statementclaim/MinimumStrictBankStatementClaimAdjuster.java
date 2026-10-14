package com.acme.finance.cashmgmt.bankstatement.statementclaim;

public record MinimumStrictBankStatementClaimAdjuster(double minimum) implements StrictBankStatementClaimStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictBankStatementClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
