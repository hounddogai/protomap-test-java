package com.acme.finance.investor.nav.threshold;

/** One step of the nav cycle calculation. */
public interface NavCycleAdjuster {
    String describe();

    double adjust(NavCycle item, double value);
}
