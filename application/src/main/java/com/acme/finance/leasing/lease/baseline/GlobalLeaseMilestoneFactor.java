package com.acme.finance.leasing.lease.baseline;

/** One step of the global lease milestone calculation. */
public interface GlobalLeaseMilestoneFactor {
    String describe();

    double adjust(GlobalLeaseMilestone item, double value);
}
