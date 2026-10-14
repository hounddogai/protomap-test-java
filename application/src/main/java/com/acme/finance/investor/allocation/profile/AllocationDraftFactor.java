package com.acme.finance.investor.allocation.profile;

/** One step of the allocation draft calculation. */
public interface AllocationDraftFactor {
    String describe();

    double adjust(AllocationDraft item, double value);
}
