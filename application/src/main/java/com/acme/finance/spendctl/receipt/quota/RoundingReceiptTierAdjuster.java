package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptTierAdjuster(double step) implements ReceiptTierFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
