package com.acme.finance.investor.nav.recorditem;

public record PercentManualNavRecordAdjuster(double percent) implements ManualNavRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualNavRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
