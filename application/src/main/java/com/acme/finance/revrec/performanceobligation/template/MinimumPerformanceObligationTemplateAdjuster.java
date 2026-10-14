package com.acme.finance.revrec.performanceobligation.template;

public record MinimumPerformanceObligationTemplateAdjuster(
        double minimum) implements PerformanceObligationTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
