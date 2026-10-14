package com.acme.finance.credit.covenant.milestone;

public record CovenantMilestoneValueDateOffsetAdjuster(double weight) implements CovenantMilestoneModifier {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(CovenantMilestone item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
