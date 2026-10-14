package com.acme.finance.investor.nav.batch;

/** One step of the nav estimate calculation. */
public interface NavEstimateModifier {
    String describe();

    double adjust(NavEstimate item, double value);
}
