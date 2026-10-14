package com.acme.finance.investor.nav.slot;

/** One step of the seasonal nav group calculation. */
public interface SeasonalNavGroupFactor {
    String describe();

    double adjust(SeasonalNavGroup item, double value);
}
