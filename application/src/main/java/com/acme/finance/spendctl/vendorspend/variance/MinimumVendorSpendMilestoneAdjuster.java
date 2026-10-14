package com.acme.finance.spendctl.vendorspend.variance;

public record MinimumVendorSpendMilestoneAdjuster(double minimum) implements VendorSpendMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VendorSpendMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
