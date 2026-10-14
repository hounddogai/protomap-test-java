package com.acme.finance.taxops.withholding.review;

public record CapWithholdingQuotaAdjuster(double cap) implements WithholdingQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingQuota item, double value) {
        return Math.min(value, cap);
    }
}
