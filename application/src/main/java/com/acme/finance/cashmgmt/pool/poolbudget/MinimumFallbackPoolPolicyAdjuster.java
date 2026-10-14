package com.acme.finance.cashmgmt.pool.poolbudget;

public record MinimumFallbackPoolPolicyAdjuster(double minimum) implements FallbackPoolPolicyModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackPoolPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
