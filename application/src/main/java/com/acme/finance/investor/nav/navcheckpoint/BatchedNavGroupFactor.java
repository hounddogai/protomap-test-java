package com.acme.finance.investor.nav.navcheckpoint;

/** One step of the batched nav group calculation. */
public interface BatchedNavGroupFactor {
    String describe();

    double adjust(BatchedNavGroup item, double value);
}
