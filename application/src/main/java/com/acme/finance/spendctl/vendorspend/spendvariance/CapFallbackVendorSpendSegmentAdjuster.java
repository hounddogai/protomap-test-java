package com.acme.finance.spendctl.vendorspend.spendvariance;

public record CapFallbackVendorSpendSegmentAdjuster(double cap) implements FallbackVendorSpendSegmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackVendorSpendSegment item, double value) {
        return Math.min(value, cap);
    }
}
