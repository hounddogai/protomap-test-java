package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

public record LenientConsolidationRuleRatioOffsetAdjuster(double weight) implements LenientConsolidationRuleModifier {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(LenientConsolidationRule item, double value) {
        return value + item.getRatio() * weight;
    }
}
