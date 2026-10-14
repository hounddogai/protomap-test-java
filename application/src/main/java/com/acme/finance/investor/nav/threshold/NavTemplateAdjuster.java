package com.acme.finance.investor.nav.threshold;

/** One step of the nav template calculation. */
public interface NavTemplateAdjuster {
    String describe();

    double adjust(NavTemplate item, double value);
}
