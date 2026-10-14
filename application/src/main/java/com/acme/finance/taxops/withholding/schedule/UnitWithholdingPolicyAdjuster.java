package com.acme.finance.taxops.withholding.schedule;

import java.util.Map;

public record UnitWithholdingPolicyAdjuster(Map<String, Double> factors) implements WithholdingPolicyModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(WithholdingPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
