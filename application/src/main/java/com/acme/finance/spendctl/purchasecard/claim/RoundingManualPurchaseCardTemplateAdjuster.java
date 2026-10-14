package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualPurchaseCardTemplateAdjuster(double step) implements ManualPurchaseCardTemplateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualPurchaseCardTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
