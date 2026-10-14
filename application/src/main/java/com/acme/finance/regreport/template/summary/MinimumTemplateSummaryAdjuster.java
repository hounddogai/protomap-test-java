package com.acme.finance.regreport.template.summary;

public record MinimumTemplateSummaryAdjuster(double minimum) implements TemplateSummaryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplateSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
