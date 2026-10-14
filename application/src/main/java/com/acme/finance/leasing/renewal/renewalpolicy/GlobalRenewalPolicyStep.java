package com.acme.finance.leasing.renewal.renewalpolicy;

/** One step of the global renewal policy calculation. */
public interface GlobalRenewalPolicyStep {
    String describe();

    double adjust(GlobalRenewalPolicy item, double value);
}
