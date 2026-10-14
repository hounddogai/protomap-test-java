package com.acme.finance.taxops.withholding.checkpoint;

public record WithholdingScheduleUpdatedAtOffsetAdjuster(double weight) implements WithholdingScheduleModifier {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(WithholdingSchedule item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
