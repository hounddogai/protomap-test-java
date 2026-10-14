package com.acme.finance.leasing.lease.slot;

/** One step of the global lease exception calculation. */
public interface GlobalLeaseExceptionStep {
    String describe();

    double adjust(GlobalLeaseException item, double value);
}
