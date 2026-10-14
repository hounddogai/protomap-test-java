package com.acme.finance.credit.creditline.milestone;

public record MinimumCreditLineSnapshotAdjuster(double minimum) implements CreditLineSnapshotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
