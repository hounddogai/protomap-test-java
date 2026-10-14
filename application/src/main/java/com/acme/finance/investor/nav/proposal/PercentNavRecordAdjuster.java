package com.acme.finance.investor.nav.proposal;

public record PercentNavRecordAdjuster(double percent) implements NavRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
