package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveFilingManifestAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveFilingManifestModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveFilingManifest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
