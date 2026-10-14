package com.acme.finance.fpna.allocation.slot;

/** One step of the lenient allocation bundle calculation. */
public interface LenientAllocationBundleStep {
    String describe();

    double adjust(LenientAllocationBundle item, double value);
}
