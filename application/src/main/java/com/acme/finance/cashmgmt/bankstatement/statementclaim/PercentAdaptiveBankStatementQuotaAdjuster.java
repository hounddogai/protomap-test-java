package com.acme.finance.cashmgmt.bankstatement.statementclaim;

public record PercentAdaptiveBankStatementQuotaAdjuster(double percent) implements AdaptiveBankStatementQuotaModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveBankStatementQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
