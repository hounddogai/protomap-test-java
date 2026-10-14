package com.acme.finance.cashmgmt.pool.entry;

public record PercentTieredPoolNoticeAdjuster(double percent) implements TieredPoolNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredPoolNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
