package com.acme.finance.cashmgmt.sweep.target;

public record PercentPendingSweepNoticeAdjuster(double percent) implements PendingSweepNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingSweepNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
