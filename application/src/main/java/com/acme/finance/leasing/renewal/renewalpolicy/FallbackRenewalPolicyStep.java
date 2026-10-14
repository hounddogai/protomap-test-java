package com.acme.finance.leasing.renewal.renewalpolicy;

/** One step of the fallback renewal policy calculation. */
public interface FallbackRenewalPolicyStep {
    String describe();

    double adjust(FallbackRenewalPolicy item, double value);
}
