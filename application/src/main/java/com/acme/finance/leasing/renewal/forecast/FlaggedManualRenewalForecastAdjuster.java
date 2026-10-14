package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualRenewalForecastAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualRenewalForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualRenewalForecast item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
