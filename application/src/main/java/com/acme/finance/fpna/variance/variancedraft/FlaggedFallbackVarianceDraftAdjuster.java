package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackVarianceDraftAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackVarianceDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackVarianceDraft item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
