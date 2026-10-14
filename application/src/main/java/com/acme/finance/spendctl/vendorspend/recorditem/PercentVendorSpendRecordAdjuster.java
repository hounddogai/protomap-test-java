package com.acme.finance.spendctl.vendorspend.recorditem;

public record PercentVendorSpendRecordAdjuster(double percent) implements VendorSpendRecordFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
