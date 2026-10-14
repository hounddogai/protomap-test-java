package com.acme.finance.investor.nav.recorditem;

/** One step of the weighted nav exception calculation. */
public interface WeightedNavExceptionStep {
    String describe();

    double adjust(WeightedNavException item, double value);
}
