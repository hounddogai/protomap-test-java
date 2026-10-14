package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientConsolidationAllocationAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientConsolidationAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientConsolidationAllocation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
