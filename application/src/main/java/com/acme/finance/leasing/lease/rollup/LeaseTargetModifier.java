package com.acme.finance.leasing.lease.rollup;

/** One step of the lease target calculation. */
public interface LeaseTargetModifier {
    String describe();

    double adjust(LeaseTarget item, double value);
}
