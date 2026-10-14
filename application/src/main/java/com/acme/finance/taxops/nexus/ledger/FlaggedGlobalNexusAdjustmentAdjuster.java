package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalNexusAdjustmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalNexusAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalNexusAdjustment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
