package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientPolicyBreachForecastAdjuster(double step) implements LenientPolicyBreachForecastStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientPolicyBreachForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
