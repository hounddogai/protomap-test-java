package com.acme.finance.cashmgmt.sweep.overrideitem;

/** One step of the fallback sweep override calculation. */
public interface FallbackSweepOverrideModifier {
    String describe();

    double adjust(FallbackSweepOverride item, double value);
}
