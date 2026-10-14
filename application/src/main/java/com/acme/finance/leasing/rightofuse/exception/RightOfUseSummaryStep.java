package com.acme.finance.leasing.rightofuse.exception;

/** One step of the right of use summary calculation. */
public interface RightOfUseSummaryStep {
    String describe();

    double adjust(RightOfUseSummary item, double value);
}
