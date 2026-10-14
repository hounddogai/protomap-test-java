package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalHeadcountPlanForecastAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalHeadcountPlanForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalHeadcountPlanForecast item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
