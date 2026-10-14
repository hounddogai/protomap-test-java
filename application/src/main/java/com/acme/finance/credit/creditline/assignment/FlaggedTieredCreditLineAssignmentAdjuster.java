package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTieredCreditLineAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements TieredCreditLineAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TieredCreditLineAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
