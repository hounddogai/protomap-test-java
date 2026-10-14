package com.acme.finance.cashmgmt.forecast.policy;

public record MinimumForecastPolicyAdjuster(double minimum) implements ForecastPolicyModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
