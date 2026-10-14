package com.acme.finance.fpna.headcountplan.planledger;

public record MinimumHeadcountPlanForecastAdjuster(double minimum) implements HeadcountPlanForecastModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
