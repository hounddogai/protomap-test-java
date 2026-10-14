package com.acme.finance.leasing.rightofuse.request;

/** One step of the legacy right of use draft calculation. */
public interface LegacyRightOfUseDraftStep {
    String describe();

    double adjust(LegacyRightOfUseDraft item, double value);
}
