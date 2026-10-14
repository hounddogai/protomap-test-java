package com.acme.finance.regreport.statutoryreturn.returndraft;

public record PercentTieredStatutoryReturnAllocationAdjuster(
        double percent) implements TieredStatutoryReturnAllocationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredStatutoryReturnAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
