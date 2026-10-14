package com.acme.finance.investor.allocation.allocationwindow;

/** One step of the global allocation window calculation. */
public interface GlobalAllocationWindowStep {
    String describe();

    double adjust(GlobalAllocationWindow item, double value);
}
