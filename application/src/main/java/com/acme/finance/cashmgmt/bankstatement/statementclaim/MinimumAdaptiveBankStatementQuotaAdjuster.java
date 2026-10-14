package com.acme.finance.cashmgmt.bankstatement.statementclaim;

public record MinimumAdaptiveBankStatementQuotaAdjuster(double minimum) implements AdaptiveBankStatementQuotaModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveBankStatementQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
