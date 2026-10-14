package com.acme.finance.cashmgmt.liquidity.allocation;

public record PercentCappedLiquidityPolicyAdjuster(double percent) implements CappedLiquidityPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedLiquidityPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
