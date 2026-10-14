package com.acme.finance.revrec.schedule.rule;

public record ManualScheduleRuleTenorDaysOffsetAdjuster(double weight) implements ManualScheduleRuleStep {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(ManualScheduleRule item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
