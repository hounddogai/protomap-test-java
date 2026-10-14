package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedAllocationLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedAllocationLedgerFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedAllocationLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
