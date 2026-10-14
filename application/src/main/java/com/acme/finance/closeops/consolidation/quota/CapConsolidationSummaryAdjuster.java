package com.acme.finance.closeops.consolidation.quota;

public record CapConsolidationSummaryAdjuster(double cap) implements ConsolidationSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationSummary item, double value) {
        return Math.min(value, cap);
    }
}
