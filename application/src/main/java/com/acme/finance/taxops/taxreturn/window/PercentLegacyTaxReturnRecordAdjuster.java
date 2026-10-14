package com.acme.finance.taxops.taxreturn.window;

public record PercentLegacyTaxReturnRecordAdjuster(double percent) implements LegacyTaxReturnRecordFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyTaxReturnRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
