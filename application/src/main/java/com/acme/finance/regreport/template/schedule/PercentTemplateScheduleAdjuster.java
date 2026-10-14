package com.acme.finance.regreport.template.schedule;

public record PercentTemplateScheduleAdjuster(double percent) implements TemplateScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
