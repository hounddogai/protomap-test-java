package com.acme.finance.spendctl.purchasecard.assignment;

public record CapPurchaseCardAssignmentAdjuster(double cap) implements PurchaseCardAssignmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardAssignment item, double value) {
        return Math.min(value, cap);
    }
}
