package com.acme.finance.credit.creditline.score;

/** One step of the credit line manifest calculation. */
public interface CreditLineManifestAdjuster {
    String describe();

    double adjust(CreditLineManifest item, double value);
}
