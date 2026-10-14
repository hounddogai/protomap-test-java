package com.acme.finance.cashmgmt.sweep.notice;

public record PercentSweepNoticeAdjuster(double percent) implements SweepNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
