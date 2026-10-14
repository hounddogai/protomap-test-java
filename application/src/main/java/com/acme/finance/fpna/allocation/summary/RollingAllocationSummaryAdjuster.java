package com.acme.finance.fpna.allocation.summary;

/** One step of the rolling allocation summary calculation. */
public interface RollingAllocationSummaryAdjuster {
    String describe();

    double adjust(RollingAllocationSummary item, double value);
}
