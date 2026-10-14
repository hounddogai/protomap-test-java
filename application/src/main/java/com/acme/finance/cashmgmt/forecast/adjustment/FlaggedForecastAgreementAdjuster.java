package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedForecastAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements ForecastAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ForecastAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
