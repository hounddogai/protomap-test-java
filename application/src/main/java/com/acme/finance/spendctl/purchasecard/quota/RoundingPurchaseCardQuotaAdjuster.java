package com.acme.finance.spendctl.purchasecard.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardQuotaAdjuster(double step) implements PurchaseCardQuotaModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
