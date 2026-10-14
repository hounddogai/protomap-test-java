package com.acme.finance.revrec.contract.bundle;

/** One step of the seasonal contract segment calculation. */
public interface SeasonalContractSegmentStep {
    String describe();

    double adjust(SeasonalContractSegment item, double value);
}
