package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementVarianceAdjuster(double step) implements BankStatementVarianceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
