package com.acme.finance.closeops.consolidation.digest;

/** One step of the consolidation digest calculation. */
public interface ConsolidationDigestFactor {
    String describe();

    double adjust(ConsolidationDigest item, double value);
}
