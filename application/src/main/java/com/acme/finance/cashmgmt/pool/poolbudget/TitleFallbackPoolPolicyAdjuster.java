package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.Map;

public record TitleFallbackPoolPolicyAdjuster(Map<String, Double> factors) implements FallbackPoolPolicyModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FallbackPoolPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
