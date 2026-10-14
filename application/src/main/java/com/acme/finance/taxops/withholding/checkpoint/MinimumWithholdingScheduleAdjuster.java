package com.acme.finance.taxops.withholding.checkpoint;

public record MinimumWithholdingScheduleAdjuster(double minimum) implements WithholdingScheduleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WithholdingSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
