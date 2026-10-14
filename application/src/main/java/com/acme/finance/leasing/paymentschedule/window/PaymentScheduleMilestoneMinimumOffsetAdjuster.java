package com.acme.finance.leasing.paymentschedule.window;

public record PaymentScheduleMilestoneMinimumOffsetAdjuster(double weight) implements PaymentScheduleMilestoneFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleMilestone item, double value) {
        return value + item.getMinimum() * weight;
    }
}
