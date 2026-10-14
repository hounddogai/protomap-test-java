package com.acme.finance.credit.exposure.exposuresegment;

/** One step of the lenient exposure manifest calculation. */
public interface LenientExposureManifestStep {
    String describe();

    double adjust(LenientExposureManifest item, double value);
}
