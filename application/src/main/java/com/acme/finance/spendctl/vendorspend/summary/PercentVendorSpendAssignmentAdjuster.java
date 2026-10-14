package com.acme.finance.spendctl.vendorspend.summary;

public record PercentVendorSpendAssignmentAdjuster(double percent) implements VendorSpendAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
