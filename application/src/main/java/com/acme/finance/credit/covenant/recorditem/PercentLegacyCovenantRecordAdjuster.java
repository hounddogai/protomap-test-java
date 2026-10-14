package com.acme.finance.credit.covenant.recorditem;

public record PercentLegacyCovenantRecordAdjuster(double percent) implements LegacyCovenantRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyCovenantRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
