package com.acme.finance.fpna.allocation.variance;

public record PercentWeightedAllocationLedgerAdjuster(double percent) implements WeightedAllocationLedgerFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedAllocationLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
