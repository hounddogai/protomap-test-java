package com.acme.finance.investor.nav.navdigest;

/** One step of the strict nav digest calculation. */
public interface StrictNavDigestFactor {
    String describe();

    double adjust(StrictNavDigest item, double value);
}
