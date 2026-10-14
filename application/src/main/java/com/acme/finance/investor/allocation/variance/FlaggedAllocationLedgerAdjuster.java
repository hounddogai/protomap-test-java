package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAllocationLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements AllocationLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AllocationLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
