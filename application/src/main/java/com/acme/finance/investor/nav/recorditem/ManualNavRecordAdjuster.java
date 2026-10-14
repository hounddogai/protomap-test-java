package com.acme.finance.investor.nav.recorditem;

/** One step of the manual nav record calculation. */
public interface ManualNavRecordAdjuster {
    String describe();

    double adjust(ManualNavRecord item, double value);
}
