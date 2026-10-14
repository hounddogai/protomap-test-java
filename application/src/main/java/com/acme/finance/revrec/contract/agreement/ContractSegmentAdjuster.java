package com.acme.finance.revrec.contract.agreement;

/** One step of the contract segment calculation. */
public interface ContractSegmentAdjuster {
    String describe();

    double adjust(ContractSegment item, double value);
}
