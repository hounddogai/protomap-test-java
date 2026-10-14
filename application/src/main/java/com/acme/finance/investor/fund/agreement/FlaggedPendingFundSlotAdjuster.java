package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingFundSlotAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingFundSlotFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingFundSlot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
