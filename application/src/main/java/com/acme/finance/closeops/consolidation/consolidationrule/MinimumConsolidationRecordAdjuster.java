package com.acme.finance.closeops.consolidation.consolidationrule;

public record MinimumConsolidationRecordAdjuster(double minimum) implements ConsolidationRecordModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
