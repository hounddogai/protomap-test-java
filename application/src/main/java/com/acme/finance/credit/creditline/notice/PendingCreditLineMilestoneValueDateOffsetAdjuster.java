package com.acme.finance.credit.creditline.notice;

public record PendingCreditLineMilestoneValueDateOffsetAdjuster(
        double weight) implements PendingCreditLineMilestoneModifier {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(PendingCreditLineMilestone item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
