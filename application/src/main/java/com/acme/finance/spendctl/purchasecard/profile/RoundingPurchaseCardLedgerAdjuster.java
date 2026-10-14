package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardLedgerAdjuster(double step) implements PurchaseCardLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
