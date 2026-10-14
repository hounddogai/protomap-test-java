package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualStatutoryReturnScoreAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualStatutoryReturnScoreModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualStatutoryReturnScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
