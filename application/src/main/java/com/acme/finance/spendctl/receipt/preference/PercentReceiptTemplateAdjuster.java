package com.acme.finance.spendctl.receipt.preference;

public record PercentReceiptTemplateAdjuster(double percent) implements ReceiptTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
