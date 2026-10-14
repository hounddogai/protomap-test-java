package com.acme.finance.revrec.contract.rollup;

public record PercentSeasonalContractAllocationAdjuster(double percent) implements SeasonalContractAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalContractAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
