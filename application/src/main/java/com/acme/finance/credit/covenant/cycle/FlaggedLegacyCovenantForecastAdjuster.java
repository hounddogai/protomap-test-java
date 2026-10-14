package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyCovenantForecastAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyCovenantForecastFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyCovenantForecast item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
