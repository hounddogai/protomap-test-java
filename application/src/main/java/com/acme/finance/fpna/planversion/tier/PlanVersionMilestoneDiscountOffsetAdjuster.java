package com.acme.finance.fpna.planversion.tier;

public record PlanVersionMilestoneDiscountOffsetAdjuster(double weight) implements PlanVersionMilestoneModifier {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(PlanVersionMilestone item, double value) {
        return value + item.getDiscount() * weight;
    }
}
