package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWithholdingCycleAdjuster(
        Registry flags,
        String flag,
        double percent) implements WithholdingCycleStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WithholdingCycle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
