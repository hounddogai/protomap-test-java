package com.acme.finance.fpna.allocation.window;

/** One step of the capped allocation draft calculation. */
public interface CappedAllocationDraftModifier {
    String describe();

    double adjust(CappedAllocationDraft item, double value);
}
