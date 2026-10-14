package com.acme.finance.revrec.schedule.slot;

public record CapScheduleRuleAdjuster(double cap) implements ScheduleRuleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleRule item, double value) {
        return Math.min(value, cap);
    }
}
