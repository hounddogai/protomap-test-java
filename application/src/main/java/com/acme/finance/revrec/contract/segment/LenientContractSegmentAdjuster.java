package com.acme.finance.revrec.contract.segment;

/** One step of the lenient contract segment calculation. */
public interface LenientContractSegmentAdjuster {
    String describe();

    double adjust(LenientContractSegment item, double value);
}
