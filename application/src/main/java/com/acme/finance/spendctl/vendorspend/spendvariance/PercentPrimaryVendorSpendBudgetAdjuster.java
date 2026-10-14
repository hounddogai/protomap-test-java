package com.acme.finance.spendctl.vendorspend.spendvariance;

public record PercentPrimaryVendorSpendBudgetAdjuster(double percent) implements PrimaryVendorSpendBudgetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryVendorSpendBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
