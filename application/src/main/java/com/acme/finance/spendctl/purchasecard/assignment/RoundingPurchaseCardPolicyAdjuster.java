package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardPolicyAdjuster(double step) implements PurchaseCardPolicyFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
