package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedForecastDraftAdjuster(
        Registry flags,
        String flag,
        double percent) implements ForecastDraftModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ForecastDraft item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
