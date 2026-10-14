package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalContractAllocationAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalContractAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalContractAllocation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
