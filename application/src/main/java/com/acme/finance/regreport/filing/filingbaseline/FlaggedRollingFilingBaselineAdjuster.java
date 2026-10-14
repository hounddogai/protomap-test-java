package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingFilingBaselineAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingFilingBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingFilingBaseline item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
