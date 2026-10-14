package com.acme.finance.closeops.elimination.threshold;

/** One step of the fallback elimination manifest calculation. */
public interface FallbackEliminationManifestModifier {
    String describe();

    double adjust(FallbackEliminationManifest item, double value);
}
