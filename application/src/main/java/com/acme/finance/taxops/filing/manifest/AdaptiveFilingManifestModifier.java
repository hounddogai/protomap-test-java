package com.acme.finance.taxops.filing.manifest;

/** One step of the adaptive filing manifest calculation. */
public interface AdaptiveFilingManifestModifier {
    String describe();

    double adjust(AdaptiveFilingManifest item, double value);
}
