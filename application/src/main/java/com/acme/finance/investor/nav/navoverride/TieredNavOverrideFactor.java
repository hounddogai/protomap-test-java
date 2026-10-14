package com.acme.finance.investor.nav.navoverride;

/** One step of the tiered nav override calculation. */
public interface TieredNavOverrideFactor {
    String describe();

    double adjust(TieredNavOverride item, double value);
}
