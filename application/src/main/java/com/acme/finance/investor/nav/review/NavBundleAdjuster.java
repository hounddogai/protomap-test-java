package com.acme.finance.investor.nav.review;

/** One step of the nav bundle calculation. */
public interface NavBundleAdjuster {
    String describe();

    double adjust(NavBundle item, double value);
}
