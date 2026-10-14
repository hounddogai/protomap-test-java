package com.acme.finance.spendctl.spendlimit.rule;

public record MinimumSpendLimitScheduleAdjuster(double minimum) implements SpendLimitScheduleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
