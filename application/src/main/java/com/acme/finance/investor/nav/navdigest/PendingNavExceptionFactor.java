package com.acme.finance.investor.nav.navdigest;

/** One step of the pending nav exception calculation. */
public interface PendingNavExceptionFactor {
    String describe();

    double adjust(PendingNavException item, double value);
}
