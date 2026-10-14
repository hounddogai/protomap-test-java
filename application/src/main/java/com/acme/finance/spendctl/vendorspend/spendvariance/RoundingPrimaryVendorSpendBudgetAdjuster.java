package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryVendorSpendBudgetAdjuster(double step) implements PrimaryVendorSpendBudgetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryVendorSpendBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
