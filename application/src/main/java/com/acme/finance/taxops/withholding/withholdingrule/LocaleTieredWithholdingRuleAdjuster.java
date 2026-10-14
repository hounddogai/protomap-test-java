package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.Map;

public record LocaleTieredWithholdingRuleAdjuster(Map<String, Double> factors) implements TieredWithholdingRuleFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(TieredWithholdingRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
