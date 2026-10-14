package com.acme.finance.cashmgmt.liquidity.allocation;

public record CapCappedLiquidityPolicyAdjuster(double cap) implements CappedLiquidityPolicyModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedLiquidityPolicy item, double value) {
        return Math.min(value, cap);
    }
}
