package com.acme.finance.leasing.renewal.policy;

/** One step of the strict renewal policy calculation. */
public interface StrictRenewalPolicyAdjuster {
    String describe();

    double adjust(StrictRenewalPolicy item, double value);
}
