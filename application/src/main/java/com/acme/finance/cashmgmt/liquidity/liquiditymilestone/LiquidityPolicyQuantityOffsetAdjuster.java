package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public record LiquidityPolicyQuantityOffsetAdjuster(double weight) implements LiquidityPolicyModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(LiquidityPolicy item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
