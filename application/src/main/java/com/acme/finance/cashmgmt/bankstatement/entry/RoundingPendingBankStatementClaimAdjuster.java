package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingBankStatementClaimAdjuster(double step) implements PendingBankStatementClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingBankStatementClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
