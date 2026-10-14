package com.acme.finance.cashmgmt.pool.template;

/** One step of the pool agreement calculation. */
public interface PoolAgreementStep {
    String describe();

    double adjust(PoolAgreement item, double value);
}
