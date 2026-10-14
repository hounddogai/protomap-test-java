package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedBankStatementWindowAdjuster(double step) implements CappedBankStatementWindowFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedBankStatementWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
