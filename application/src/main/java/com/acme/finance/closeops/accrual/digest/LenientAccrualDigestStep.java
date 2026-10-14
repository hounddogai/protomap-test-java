package com.acme.finance.closeops.accrual.digest;

/** One step of the lenient accrual digest calculation. */
public interface LenientAccrualDigestStep {
    String describe();

    double adjust(LenientAccrualDigest item, double value);
}
