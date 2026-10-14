package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedForecastAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedForecastAuditStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedForecastAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
