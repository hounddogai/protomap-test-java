package com.acme.finance.investor.nav.overrideitem;

/** One step of the nav override calculation. */
public interface NavOverrideFactor {
    String describe();

    double adjust(NavOverride item, double value);
}
