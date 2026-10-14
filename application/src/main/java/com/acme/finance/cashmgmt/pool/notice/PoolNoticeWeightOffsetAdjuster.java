package com.acme.finance.cashmgmt.pool.notice;

public record PoolNoticeWeightOffsetAdjuster(double weight) implements PoolNoticeModifier {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(PoolNotice item, double value) {
        return value + item.getWeight() * weight;
    }
}
