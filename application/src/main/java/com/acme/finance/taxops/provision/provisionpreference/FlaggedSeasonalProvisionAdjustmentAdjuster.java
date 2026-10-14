package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalProvisionAdjustmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalProvisionAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalProvisionAdjustment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
