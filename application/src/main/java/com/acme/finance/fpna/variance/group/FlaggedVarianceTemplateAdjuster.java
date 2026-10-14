package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.flags.Registry;

public record FlaggedVarianceTemplateAdjuster(
        Registry flags,
        String flag,
        double percent) implements VarianceTemplateStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(VarianceTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
