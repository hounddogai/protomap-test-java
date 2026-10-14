package com.acme.finance.investor.nav.budget;

/** One step of the nav schedule calculation. */
public interface NavScheduleAdjuster {
    String describe();

    double adjust(NavSchedule item, double value);
}
