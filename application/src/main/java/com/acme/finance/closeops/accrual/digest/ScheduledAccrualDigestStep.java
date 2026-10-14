package com.acme.finance.closeops.accrual.digest;

/** One step of the scheduled accrual digest calculation. */
public interface ScheduledAccrualDigestStep {
    String describe();

    double adjust(ScheduledAccrualDigest item, double value);
}
