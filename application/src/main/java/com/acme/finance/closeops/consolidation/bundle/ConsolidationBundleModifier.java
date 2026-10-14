package com.acme.finance.closeops.consolidation.bundle;

/** One step of the consolidation bundle calculation. */
public interface ConsolidationBundleModifier {
    String describe();

    double adjust(ConsolidationBundle item, double value);
}
