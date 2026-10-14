package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualBankStatementRollupAdjuster(double step) implements ManualBankStatementRollupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualBankStatementRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
