package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedForecastManifestAdjuster(
        Registry flags,
        String flag,
        double percent) implements ForecastManifestModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ForecastManifest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
