package com.acme.finance.credit.covenant.rollup;

/** One step of the covenant digest calculation. */
public interface CovenantDigestStep {
    String describe();

    double adjust(CovenantDigest item, double value);
}
