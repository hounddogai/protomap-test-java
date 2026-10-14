package com.acme.finance.fpna.allocation.variance;

public record MinimumWeightedAllocationLedgerAdjuster(double minimum) implements WeightedAllocationLedgerFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedAllocationLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
