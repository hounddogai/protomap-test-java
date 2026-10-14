package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveBankStatementQuotaAdjuster(double step) implements AdaptiveBankStatementQuotaModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveBankStatementQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
