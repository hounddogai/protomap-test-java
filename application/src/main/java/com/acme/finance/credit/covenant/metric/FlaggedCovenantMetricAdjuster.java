package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCovenantMetricAdjuster(Registry flags, String flag, double percent) implements CovenantMetricStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CovenantMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
