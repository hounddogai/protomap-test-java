package com.acme.finance.revrec.schedule.variance;

public record MinimumScheduleVarianceAdjuster(double minimum) implements ScheduleVarianceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
