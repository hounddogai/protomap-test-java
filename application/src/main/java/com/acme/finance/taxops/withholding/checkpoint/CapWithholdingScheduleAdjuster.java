package com.acme.finance.taxops.withholding.checkpoint;

public record CapWithholdingScheduleAdjuster(double cap) implements WithholdingScheduleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingSchedule item, double value) {
        return Math.min(value, cap);
    }
}
