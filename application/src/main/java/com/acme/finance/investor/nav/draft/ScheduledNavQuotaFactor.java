package com.acme.finance.investor.nav.draft;

/** One step of the scheduled nav quota calculation. */
public interface ScheduledNavQuotaFactor {
    String describe();

    double adjust(ScheduledNavQuota item, double value);
}
