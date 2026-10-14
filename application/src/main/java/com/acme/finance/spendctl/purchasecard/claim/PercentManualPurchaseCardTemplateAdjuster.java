package com.acme.finance.spendctl.purchasecard.claim;

public record PercentManualPurchaseCardTemplateAdjuster(double percent) implements ManualPurchaseCardTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualPurchaseCardTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
