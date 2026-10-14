package com.acme.finance.investor.nav.digest;

/** One step of the rolling nav digest calculation. */
public interface RollingNavDigestModifier {
    String describe();

    double adjust(RollingNavDigest item, double value);
}
