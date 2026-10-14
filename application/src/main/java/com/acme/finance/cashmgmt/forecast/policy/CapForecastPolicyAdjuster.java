package com.acme.finance.cashmgmt.forecast.policy;

public record CapForecastPolicyAdjuster(double cap) implements ForecastPolicyModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastPolicy item, double value) {
        return Math.min(value, cap);
    }
}
