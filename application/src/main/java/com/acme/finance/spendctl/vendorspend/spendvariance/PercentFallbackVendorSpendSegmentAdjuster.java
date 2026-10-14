package com.acme.finance.spendctl.vendorspend.spendvariance;

public record PercentFallbackVendorSpendSegmentAdjuster(double percent) implements FallbackVendorSpendSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackVendorSpendSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
