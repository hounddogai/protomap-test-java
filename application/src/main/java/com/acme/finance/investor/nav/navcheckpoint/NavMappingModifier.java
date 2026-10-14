package com.acme.finance.investor.nav.navcheckpoint;

/** One step of the nav mapping calculation. */
public interface NavMappingModifier {
    String describe();

    double adjust(NavMapping item, double value);
}
