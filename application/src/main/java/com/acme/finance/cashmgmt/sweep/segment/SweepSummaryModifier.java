package com.acme.finance.cashmgmt.sweep.segment;

/** One step of the sweep summary calculation. */
public interface SweepSummaryModifier {
    String describe();

    double adjust(SweepSummary item, double value);
}
