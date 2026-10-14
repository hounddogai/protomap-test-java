package com.acme.finance.cashmgmt.sweep.target;

public record CapPendingSweepNoticeAdjuster(double cap) implements PendingSweepNoticeModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingSweepNotice item, double value) {
        return Math.min(value, cap);
    }
}
