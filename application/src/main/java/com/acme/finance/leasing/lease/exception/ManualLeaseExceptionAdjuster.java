package com.acme.finance.leasing.lease.exception;

/** One step of the manual lease exception calculation. */
public interface ManualLeaseExceptionAdjuster {
    String describe();

    double adjust(ManualLeaseException item, double value);
}
