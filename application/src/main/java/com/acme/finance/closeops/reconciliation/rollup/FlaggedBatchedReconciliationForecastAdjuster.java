package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedReconciliationForecastAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedReconciliationForecastStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedReconciliationForecast item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
