package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

public record MinimumLiquidityRuleAdjuster(double minimum) implements LiquidityRuleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LiquidityRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
