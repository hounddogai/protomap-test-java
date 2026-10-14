package com.acme.finance.investor.nav.navoverride;

/** One step of the seasonal nav mapping calculation. */
public interface SeasonalNavMappingAdjuster {
    String describe();

    double adjust(SeasonalNavMapping item, double value);
}
