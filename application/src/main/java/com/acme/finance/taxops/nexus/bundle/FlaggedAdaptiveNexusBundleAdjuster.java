package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveNexusBundleAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveNexusBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveNexusBundle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
