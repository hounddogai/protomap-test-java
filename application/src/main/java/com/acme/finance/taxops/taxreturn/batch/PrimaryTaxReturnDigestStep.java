package com.acme.finance.taxops.taxreturn.batch;

/** One step of the primary tax return digest calculation. */
public interface PrimaryTaxReturnDigestStep {
    String describe();

    double adjust(PrimaryTaxReturnDigest item, double value);
}
