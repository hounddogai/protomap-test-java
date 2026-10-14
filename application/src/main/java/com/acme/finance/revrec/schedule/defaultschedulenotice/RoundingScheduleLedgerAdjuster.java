package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleLedgerAdjuster(double step) implements ScheduleLedgerModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
