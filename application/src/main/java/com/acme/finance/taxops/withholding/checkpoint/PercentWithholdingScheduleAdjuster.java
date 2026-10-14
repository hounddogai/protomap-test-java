package com.acme.finance.taxops.withholding.checkpoint;

public record PercentWithholdingScheduleAdjuster(double percent) implements WithholdingScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
