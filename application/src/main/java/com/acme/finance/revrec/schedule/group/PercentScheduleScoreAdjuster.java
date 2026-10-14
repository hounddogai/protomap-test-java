package com.acme.finance.revrec.schedule.group;

public record PercentScheduleScoreAdjuster(double percent) implements ScheduleScoreFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
