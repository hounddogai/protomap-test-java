package com.acme.finance.closeops.consolidation.quota;

public record ConsolidationSummaryWindowDaysOffsetAdjuster(double weight) implements ConsolidationSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(ConsolidationSummary item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
