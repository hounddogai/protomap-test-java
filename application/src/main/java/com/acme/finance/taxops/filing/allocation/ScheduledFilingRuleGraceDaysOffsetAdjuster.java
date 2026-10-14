package com.acme.finance.taxops.filing.allocation;

public record ScheduledFilingRuleGraceDaysOffsetAdjuster(double weight) implements ScheduledFilingRuleStep {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(ScheduledFilingRule item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
