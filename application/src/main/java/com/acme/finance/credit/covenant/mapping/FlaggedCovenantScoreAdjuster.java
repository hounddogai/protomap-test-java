package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCovenantScoreAdjuster(
        Registry flags,
        String flag,
        double percent) implements CovenantScoreModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CovenantScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
