package com.acme.finance.closeops.consolidation.rule;

/** One step of the consolidation score calculation. */
public interface ConsolidationScoreModifier {
    String describe();

    double adjust(ConsolidationScore item, double value);
}
