package com.acme.finance.cashmgmt.pool.notice;

public record MinimumPoolNoticeAdjuster(double minimum) implements PoolNoticeModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
