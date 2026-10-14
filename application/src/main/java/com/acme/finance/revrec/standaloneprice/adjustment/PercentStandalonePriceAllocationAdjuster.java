package com.acme.finance.revrec.standaloneprice.adjustment;

public record PercentStandalonePriceAllocationAdjuster(double percent) implements StandalonePriceAllocationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
