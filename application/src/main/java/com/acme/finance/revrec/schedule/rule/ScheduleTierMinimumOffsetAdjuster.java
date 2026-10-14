package com.acme.finance.revrec.schedule.rule;

public record ScheduleTierMinimumOffsetAdjuster(double weight) implements ScheduleTierStep {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(ScheduleTier item, double value) {
        return value + item.getMinimum() * weight;
    }
}
