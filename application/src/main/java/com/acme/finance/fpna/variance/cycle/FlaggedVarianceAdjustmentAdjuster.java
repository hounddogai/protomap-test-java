package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVarianceAdjustmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements VarianceAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VarianceAdjustment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
