package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalNavMappingAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalNavMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalNavMapping item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
