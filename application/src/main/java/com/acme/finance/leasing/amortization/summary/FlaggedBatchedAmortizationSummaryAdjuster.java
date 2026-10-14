package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedAmortizationSummaryAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedAmortizationSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedAmortizationSummary item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
