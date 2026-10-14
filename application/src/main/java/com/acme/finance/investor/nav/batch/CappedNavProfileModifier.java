package com.acme.finance.investor.nav.batch;

/** One step of the capped nav profile calculation. */
public interface CappedNavProfileModifier {
    String describe();

    double adjust(CappedNavProfile item, double value);
}
