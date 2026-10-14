package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import java.util.Map;

public record LabelLenientConsolidationRuleAdjuster(
        Map<String, Double> factors) implements LenientConsolidationRuleModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LenientConsolidationRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
