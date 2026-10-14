package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCreditLineMilestoneAdjuster(
        Registry flags,
        String flag,
        double percent) implements CreditLineMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CreditLineMilestone item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
