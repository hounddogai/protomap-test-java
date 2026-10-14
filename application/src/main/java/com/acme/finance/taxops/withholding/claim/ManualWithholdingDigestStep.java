package com.acme.finance.taxops.withholding.claim;

/** One step of the manual withholding digest calculation. */
public interface ManualWithholdingDigestStep {
    String describe();

    double adjust(ManualWithholdingDigest item, double value);
}
