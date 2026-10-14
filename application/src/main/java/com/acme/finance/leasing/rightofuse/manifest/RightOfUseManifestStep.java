package com.acme.finance.leasing.rightofuse.manifest;

/** One step of the right of use manifest calculation. */
public interface RightOfUseManifestStep {
    String describe();

    double adjust(RightOfUseManifest item, double value);
}
