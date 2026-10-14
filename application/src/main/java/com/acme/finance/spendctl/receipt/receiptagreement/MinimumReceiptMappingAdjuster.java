package com.acme.finance.spendctl.receipt.receiptagreement;

public record MinimumReceiptMappingAdjuster(double minimum) implements ReceiptMappingAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReceiptMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
