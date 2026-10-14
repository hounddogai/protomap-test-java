package com.acme.finance.fpna.variance.cycle;

public record PercentVarianceLedgerAdjuster(double percent) implements VarianceLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
