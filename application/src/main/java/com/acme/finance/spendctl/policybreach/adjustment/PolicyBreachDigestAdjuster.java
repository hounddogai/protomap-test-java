package com.acme.finance.spendctl.policybreach.adjustment;

/** One step of the policy breach digest calculation. */
public interface PolicyBreachDigestAdjuster {
    String describe();

    double adjust(PolicyBreachDigest item, double value);
}
