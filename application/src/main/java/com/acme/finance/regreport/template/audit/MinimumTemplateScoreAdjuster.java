package com.acme.finance.regreport.template.audit;

public record MinimumTemplateScoreAdjuster(double minimum) implements TemplateScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplateScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
