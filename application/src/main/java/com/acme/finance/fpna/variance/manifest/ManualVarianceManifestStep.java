package com.acme.finance.fpna.variance.manifest;

/** One step of the manual variance manifest calculation. */
public interface ManualVarianceManifestStep {
    String describe();

    double adjust(ManualVarianceManifest item, double value);
}
