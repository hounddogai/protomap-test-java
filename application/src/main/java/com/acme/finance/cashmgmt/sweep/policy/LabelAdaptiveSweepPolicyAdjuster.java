package com.acme.finance.cashmgmt.sweep.policy;

import java.util.Map;

public record LabelAdaptiveSweepPolicyAdjuster(Map<String, Double> factors) implements AdaptiveSweepPolicyModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AdaptiveSweepPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
