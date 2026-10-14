package com.acme.finance.credit.creditline.audit;

/** One step of the credit line digest calculation. */
public interface CreditLineDigestModifier {
    String describe();

    double adjust(CreditLineDigest item, double value);
}
