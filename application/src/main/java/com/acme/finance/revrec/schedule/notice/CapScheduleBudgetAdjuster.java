package com.acme.finance.revrec.schedule.notice;

public record CapScheduleBudgetAdjuster(double cap) implements ScheduleBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleBudget item, double value) {
        return Math.min(value, cap);
    }
}
