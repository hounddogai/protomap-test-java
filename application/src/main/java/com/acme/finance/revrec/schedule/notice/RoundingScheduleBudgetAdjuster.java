package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleBudgetAdjuster(double step) implements ScheduleBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
