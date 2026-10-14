package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryStatutoryReturnVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryStatutoryReturnVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
