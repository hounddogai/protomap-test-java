package com.acme.finance.fpna.variance.draft;

public record CapVarianceNoticeAdjuster(double cap) implements VarianceNoticeStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VarianceNotice item, double value) {
        return Math.min(value, cap);
    }
}
