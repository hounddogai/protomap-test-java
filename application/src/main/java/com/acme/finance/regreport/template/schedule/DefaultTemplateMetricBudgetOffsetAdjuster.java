package com.acme.finance.regreport.template.schedule;

public record DefaultTemplateMetricBudgetOffsetAdjuster(double weight) implements DefaultTemplateMetricStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(DefaultTemplateMetric item, double value) {
        return value + item.getBudget() * weight;
    }
}
