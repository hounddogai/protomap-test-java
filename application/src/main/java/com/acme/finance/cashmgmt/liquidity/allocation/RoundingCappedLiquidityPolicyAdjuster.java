package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedLiquidityPolicyAdjuster(double step) implements CappedLiquidityPolicyModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedLiquidityPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
