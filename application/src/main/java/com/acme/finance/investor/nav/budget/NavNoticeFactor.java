package com.acme.finance.investor.nav.budget;

/** One step of the nav notice calculation. */
public interface NavNoticeFactor {
    String describe();

    double adjust(NavNotice item, double value);
}
