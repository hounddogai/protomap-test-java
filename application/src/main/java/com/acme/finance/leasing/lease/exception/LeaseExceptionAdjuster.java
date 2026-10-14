package com.acme.finance.leasing.lease.exception;

/** One step of the lease exception calculation. */
public interface LeaseExceptionAdjuster {
    String describe();

    double adjust(LeaseException item, double value);
}
