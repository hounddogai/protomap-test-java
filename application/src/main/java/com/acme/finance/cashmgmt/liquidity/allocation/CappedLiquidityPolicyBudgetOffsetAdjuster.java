package com.acme.finance.cashmgmt.liquidity.allocation;

public record CappedLiquidityPolicyBudgetOffsetAdjuster(double weight) implements CappedLiquidityPolicyModifier {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(CappedLiquidityPolicy item, double value) {
        return value + item.getBudget() * weight;
    }
}
