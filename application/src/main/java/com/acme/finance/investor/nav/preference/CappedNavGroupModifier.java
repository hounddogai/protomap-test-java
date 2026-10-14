package com.acme.finance.investor.nav.preference;

/** One step of the capped nav group calculation. */
public interface CappedNavGroupModifier {
    String describe();

    double adjust(CappedNavGroup item, double value);
}
