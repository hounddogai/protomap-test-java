package com.acme.finance.taxops.filing.request;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFilingMetricAdjuster(Registry flags, String flag, double percent) implements FilingMetricModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FilingMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
