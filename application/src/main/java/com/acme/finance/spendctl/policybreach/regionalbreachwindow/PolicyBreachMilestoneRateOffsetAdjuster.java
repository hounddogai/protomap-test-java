package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

public record PolicyBreachMilestoneRateOffsetAdjuster(double weight) implements PolicyBreachMilestoneStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachMilestone item, double value) {
        return value + item.getRate() * weight;
    }
}
