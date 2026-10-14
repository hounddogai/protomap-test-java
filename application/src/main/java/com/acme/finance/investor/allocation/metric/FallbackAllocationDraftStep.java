package com.acme.finance.investor.allocation.metric;

/** One step of the fallback allocation draft calculation. */
public interface FallbackAllocationDraftStep {
    String describe();

    double adjust(FallbackAllocationDraft item, double value);
}
