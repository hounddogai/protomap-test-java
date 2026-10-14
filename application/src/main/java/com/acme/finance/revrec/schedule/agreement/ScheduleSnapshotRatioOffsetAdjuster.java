package com.acme.finance.revrec.schedule.agreement;

public record ScheduleSnapshotRatioOffsetAdjuster(double weight) implements ScheduleSnapshotStep {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(ScheduleSnapshot item, double value) {
        return value + item.getRatio() * weight;
    }
}
