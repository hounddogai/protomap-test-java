package com.acme.finance.spendctl.vendorspend.spendvariance;

public record MinimumPrimaryVendorSpendBudgetAdjuster(double minimum) implements PrimaryVendorSpendBudgetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryVendorSpendBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
