package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingConsolidationRecordAdjuster(double step) implements ConsolidationRecordModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ConsolidationRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
