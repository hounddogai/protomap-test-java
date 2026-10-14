package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public record PercentLiquidityPolicyAdjuster(double percent) implements LiquidityPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
