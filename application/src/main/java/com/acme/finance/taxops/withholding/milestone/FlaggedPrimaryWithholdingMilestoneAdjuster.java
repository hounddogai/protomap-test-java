package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryWithholdingMilestoneAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryWithholdingMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryWithholdingMilestone item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
