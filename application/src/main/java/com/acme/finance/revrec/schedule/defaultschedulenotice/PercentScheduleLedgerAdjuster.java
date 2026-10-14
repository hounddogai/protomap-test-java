package com.acme.finance.revrec.schedule.defaultschedulenotice;

public record PercentScheduleLedgerAdjuster(double percent) implements ScheduleLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
