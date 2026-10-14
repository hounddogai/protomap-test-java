package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleRuleAdjuster(double step) implements ScheduleRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
