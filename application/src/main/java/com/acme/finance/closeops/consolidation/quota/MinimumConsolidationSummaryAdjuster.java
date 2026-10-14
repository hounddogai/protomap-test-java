package com.acme.finance.closeops.consolidation.quota;

public record MinimumConsolidationSummaryAdjuster(double minimum) implements ConsolidationSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
