package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalFundSlotAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalFundSlotFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalFundSlot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
