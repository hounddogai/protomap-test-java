package com.acme.finance.credit.creditline.milestone;

public record PercentCreditLineSnapshotAdjuster(double percent) implements CreditLineSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
