package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveVarianceProfileAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveVarianceProfileStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveVarianceProfile item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
