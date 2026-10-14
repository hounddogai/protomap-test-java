package com.acme.finance.fpna.variance.notice;

public record CapPrimaryVarianceNoticeAdjuster(double cap) implements PrimaryVarianceNoticeFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryVarianceNotice item, double value) {
        return Math.min(value, cap);
    }
}
