package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWithholdingMetricAdjuster(
        Registry flags,
        String flag,
        double percent) implements WithholdingMetricStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WithholdingMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
