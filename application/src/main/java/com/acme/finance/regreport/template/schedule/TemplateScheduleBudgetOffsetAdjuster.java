package com.acme.finance.regreport.template.schedule;

public record TemplateScheduleBudgetOffsetAdjuster(double weight) implements TemplateScheduleFactor {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(TemplateSchedule item, double value) {
        return value + item.getBudget() * weight;
    }
}
