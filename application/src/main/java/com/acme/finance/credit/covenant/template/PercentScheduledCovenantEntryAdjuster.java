package com.acme.finance.credit.covenant.template;

public record PercentScheduledCovenantEntryAdjuster(double percent) implements ScheduledCovenantEntryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledCovenantEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
