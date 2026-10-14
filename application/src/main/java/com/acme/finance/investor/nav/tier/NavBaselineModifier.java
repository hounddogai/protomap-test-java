package com.acme.finance.investor.nav.tier;

/** One step of the nav baseline calculation. */
public interface NavBaselineModifier {
    String describe();

    double adjust(NavBaseline item, double value);
}
