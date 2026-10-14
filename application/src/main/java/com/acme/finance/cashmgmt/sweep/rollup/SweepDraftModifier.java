package com.acme.finance.cashmgmt.sweep.rollup;

/** One step of the sweep draft calculation. */
public interface SweepDraftModifier {
    String describe();

    double adjust(SweepDraft item, double value);
}
