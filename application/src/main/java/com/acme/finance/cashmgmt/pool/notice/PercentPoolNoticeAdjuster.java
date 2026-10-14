package com.acme.finance.cashmgmt.pool.notice;

public record PercentPoolNoticeAdjuster(double percent) implements PoolNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
