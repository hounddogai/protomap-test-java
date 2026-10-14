package com.acme.finance.closeops.consolidation.review;

/** One step of the tiered consolidation exception calculation. */
public interface TieredConsolidationExceptionModifier {
    String describe();

    double adjust(TieredConsolidationException item, double value);
}
