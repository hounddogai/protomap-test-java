package com.acme.finance.fpna.headcountplan.template;

public record MinimumHeadcountPlanTemplateAdjuster(double minimum) implements HeadcountPlanTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
