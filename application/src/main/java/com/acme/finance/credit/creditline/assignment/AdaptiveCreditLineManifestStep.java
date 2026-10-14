package com.acme.finance.credit.creditline.assignment;

/** One step of the adaptive credit line manifest calculation. */
public interface AdaptiveCreditLineManifestStep {
    String describe();

    double adjust(AdaptiveCreditLineManifest item, double value);
}
