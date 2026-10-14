package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualPurchaseCardSlotAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualPurchaseCardSlotFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualPurchaseCardSlot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
