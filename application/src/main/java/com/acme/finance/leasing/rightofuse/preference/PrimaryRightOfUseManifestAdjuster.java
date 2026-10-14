package com.acme.finance.leasing.rightofuse.preference;

/** One step of the primary right of use manifest calculation. */
public interface PrimaryRightOfUseManifestAdjuster {
    String describe();

    double adjust(PrimaryRightOfUseManifest item, double value);
}
