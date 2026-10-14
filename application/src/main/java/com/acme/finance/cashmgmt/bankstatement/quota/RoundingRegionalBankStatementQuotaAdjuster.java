package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalBankStatementQuotaAdjuster(double step) implements RegionalBankStatementQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalBankStatementQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
