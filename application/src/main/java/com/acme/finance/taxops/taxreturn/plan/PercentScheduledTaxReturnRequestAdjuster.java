package com.acme.finance.taxops.taxreturn.plan;

public record PercentScheduledTaxReturnRequestAdjuster(double percent) implements ScheduledTaxReturnRequestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledTaxReturnRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
