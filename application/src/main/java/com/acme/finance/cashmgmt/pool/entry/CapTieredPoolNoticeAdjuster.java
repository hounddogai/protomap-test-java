package com.acme.finance.cashmgmt.pool.entry;

public record CapTieredPoolNoticeAdjuster(double cap) implements TieredPoolNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredPoolNotice item, double value) {
        return Math.min(value, cap);
    }
}
