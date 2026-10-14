package com.acme.finance.investor.nav.window;

/** One step of the nav digest calculation. */
public interface NavDigestStep {
    String describe();

    double adjust(NavDigest item, double value);
}
