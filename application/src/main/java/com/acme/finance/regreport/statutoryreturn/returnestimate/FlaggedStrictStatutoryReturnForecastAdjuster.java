package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictStatutoryReturnForecastAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictStatutoryReturnForecastStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictStatutoryReturnForecast item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
