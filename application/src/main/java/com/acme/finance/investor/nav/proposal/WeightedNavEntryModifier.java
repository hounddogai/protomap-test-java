package com.acme.finance.investor.nav.proposal;

/** One step of the weighted nav entry calculation. */
public interface WeightedNavEntryModifier {
    String describe();

    double adjust(WeightedNavEntry item, double value);
}
