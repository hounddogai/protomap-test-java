package com.acme.finance.regreport.statutoryreturn.notice;

/** One step of the statutory return entry calculation. */
public interface StatutoryReturnEntryAdjuster {
    String describe();

    double adjust(StatutoryReturnEntry item, double value);
}
