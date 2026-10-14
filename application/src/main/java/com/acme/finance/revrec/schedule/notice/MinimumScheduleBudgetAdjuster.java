package com.acme.finance.revrec.schedule.notice;

public record MinimumScheduleBudgetAdjuster(double minimum) implements ScheduleBudgetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
