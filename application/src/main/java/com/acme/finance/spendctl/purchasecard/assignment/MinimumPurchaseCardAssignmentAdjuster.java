package com.acme.finance.spendctl.purchasecard.assignment;

public record MinimumPurchaseCardAssignmentAdjuster(double minimum) implements PurchaseCardAssignmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PurchaseCardAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
