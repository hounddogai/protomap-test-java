package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingConsolidationDraftAdjuster(double step) implements ConsolidationDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ConsolidationDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
