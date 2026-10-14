package com.acme.finance.taxops.withholding.estimate;

public record ScheduledWithholdingNoticeWeightOffsetAdjuster(double weight) implements ScheduledWithholdingNoticeStep {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(ScheduledWithholdingNotice item, double value) {
        return value + item.getWeight() * weight;
    }
}
