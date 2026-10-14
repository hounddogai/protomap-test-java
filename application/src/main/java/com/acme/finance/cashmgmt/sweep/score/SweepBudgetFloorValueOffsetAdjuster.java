package com.acme.finance.cashmgmt.sweep.score;

public record SweepBudgetFloorValueOffsetAdjuster(double weight) implements SweepBudgetModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(SweepBudget item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
