package com.acme.finance.taxops.taxlot.cycle;

public record PercentTaxLotCycleAdjuster(double percent) implements TaxLotCycleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
