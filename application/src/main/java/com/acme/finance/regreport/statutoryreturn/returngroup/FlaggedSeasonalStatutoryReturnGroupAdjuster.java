package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalStatutoryReturnGroupAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalStatutoryReturnGroupFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalStatutoryReturnGroup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
