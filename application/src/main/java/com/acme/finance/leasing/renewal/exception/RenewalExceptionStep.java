package com.acme.finance.leasing.renewal.exception;

/** One step of the renewal exception calculation. */
public interface RenewalExceptionStep {
    String describe();

    double adjust(RenewalException item, double value);
}
