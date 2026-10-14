package com.acme.finance.investor.nav.template;

/** One step of the nav exception calculation. */
public interface NavExceptionAdjuster {
    String describe();

    double adjust(NavException item, double value);
}
