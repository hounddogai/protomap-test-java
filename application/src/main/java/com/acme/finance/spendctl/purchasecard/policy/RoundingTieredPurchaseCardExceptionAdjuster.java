package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredPurchaseCardExceptionAdjuster(double step) implements TieredPurchaseCardExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredPurchaseCardException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
