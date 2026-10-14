package com.acme.finance.cashmgmt.bankstatement.statementclaim;

public record PercentStrictBankStatementClaimAdjuster(double percent) implements StrictBankStatementClaimStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictBankStatementClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
