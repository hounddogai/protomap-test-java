package com.acme.finance.investor.nav.proposal;

/** One step of the nav record calculation. */
public interface NavRecordAdjuster {
    String describe();

    double adjust(NavRecord item, double value);
}
