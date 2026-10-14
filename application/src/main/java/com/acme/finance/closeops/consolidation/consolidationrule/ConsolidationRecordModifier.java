package com.acme.finance.closeops.consolidation.consolidationrule;

/** One step of the consolidation record calculation. */
public interface ConsolidationRecordModifier {
    String describe();

    double adjust(ConsolidationRecord item, double value);
}
