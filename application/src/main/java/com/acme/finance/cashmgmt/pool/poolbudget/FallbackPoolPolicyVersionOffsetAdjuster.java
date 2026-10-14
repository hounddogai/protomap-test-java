package com.acme.finance.cashmgmt.pool.poolbudget;

public record FallbackPoolPolicyVersionOffsetAdjuster(double weight) implements FallbackPoolPolicyModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(FallbackPoolPolicy item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
