package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingBankStatementEntryAdjuster(double step) implements PendingBankStatementEntryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingBankStatementEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
