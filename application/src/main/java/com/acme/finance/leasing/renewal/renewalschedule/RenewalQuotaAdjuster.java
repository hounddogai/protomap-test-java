package com.acme.finance.leasing.renewal.renewalschedule;

/** One step of the renewal quota calculation. */
public interface RenewalQuotaAdjuster {
    String describe();

    double adjust(RenewalQuota item, double value);
}
