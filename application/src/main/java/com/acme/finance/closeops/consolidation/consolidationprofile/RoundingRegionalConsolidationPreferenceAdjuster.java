package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalConsolidationPreferenceAdjuster(
        double step) implements RegionalConsolidationPreferenceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalConsolidationPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
