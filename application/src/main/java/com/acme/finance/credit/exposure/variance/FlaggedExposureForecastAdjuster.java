package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedExposureForecastAdjuster(
        Registry flags,
        String flag,
        double percent) implements ExposureForecastFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ExposureForecast item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
