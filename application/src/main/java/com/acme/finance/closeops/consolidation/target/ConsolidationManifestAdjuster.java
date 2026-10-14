package com.acme.finance.closeops.consolidation.target;

/** One step of the consolidation manifest calculation. */
public interface ConsolidationManifestAdjuster {
    String describe();

    double adjust(ConsolidationManifest item, double value);
}
