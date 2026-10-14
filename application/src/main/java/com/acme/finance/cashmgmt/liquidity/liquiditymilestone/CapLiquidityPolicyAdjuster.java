package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public record CapLiquidityPolicyAdjuster(double cap) implements LiquidityPolicyModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityPolicy item, double value) {
        return Math.min(value, cap);
    }
}
