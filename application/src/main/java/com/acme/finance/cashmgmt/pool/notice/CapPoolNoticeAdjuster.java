package com.acme.finance.cashmgmt.pool.notice;

public record CapPoolNoticeAdjuster(double cap) implements PoolNoticeModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolNotice item, double value) {
        return Math.min(value, cap);
    }
}
