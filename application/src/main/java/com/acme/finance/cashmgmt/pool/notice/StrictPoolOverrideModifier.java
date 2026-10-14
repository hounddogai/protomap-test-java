package com.acme.finance.cashmgmt.pool.notice;

/** One step of the strict pool override calculation. */
public interface StrictPoolOverrideModifier {
    String describe();

    double adjust(StrictPoolOverride item, double value);
}
