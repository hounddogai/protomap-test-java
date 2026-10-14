package com.acme.finance.investor.fund.batch;

/** One step of the pending fund assignment calculation. */
public interface PendingFundAssignmentAdjuster {
    String describe();

    double adjust(PendingFundAssignment item, double value);
}
