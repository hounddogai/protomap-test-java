package com.acme.finance.spendctl.vendorspend.spendvariance;

public record CapPrimaryVendorSpendBudgetAdjuster(double cap) implements PrimaryVendorSpendBudgetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryVendorSpendBudget item, double value) {
        return Math.min(value, cap);
    }
}
