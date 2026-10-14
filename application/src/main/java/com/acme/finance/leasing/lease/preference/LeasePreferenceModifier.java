package com.acme.finance.leasing.lease.preference;

/** One step of the lease preference calculation. */
public interface LeasePreferenceModifier {
    String describe();

    double adjust(LeasePreference item, double value);
}
