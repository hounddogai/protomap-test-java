package com.acme.finance.leasing.rightofuse.userollup;

public record CapRightOfUseQuotaAdjuster(double cap) implements RightOfUseQuotaFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RightOfUseQuota item, double value) {
        return Math.min(value, cap);
    }
}
