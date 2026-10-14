package com.acme.finance.leasing.lease.leasepreference;

/** One step of the rolling lease preference calculation. */
public interface RollingLeasePreferenceAdjuster {
    String describe();

    double adjust(RollingLeasePreference item, double value);
}
