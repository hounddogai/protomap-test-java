package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateScheduleAdjuster(double step) implements TemplateScheduleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
