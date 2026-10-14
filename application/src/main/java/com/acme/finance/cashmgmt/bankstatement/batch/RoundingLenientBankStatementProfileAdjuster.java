package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientBankStatementProfileAdjuster(double step) implements LenientBankStatementProfileAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientBankStatementProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
