package com.acme.finance.taxops.taxreturn.window;

public record PercentTaxReturnWindowAdjuster(double percent) implements TaxReturnWindowFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
