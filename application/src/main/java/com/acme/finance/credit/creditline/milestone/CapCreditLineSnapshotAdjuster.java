package com.acme.finance.credit.creditline.milestone;

public record CapCreditLineSnapshotAdjuster(double cap) implements CreditLineSnapshotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
