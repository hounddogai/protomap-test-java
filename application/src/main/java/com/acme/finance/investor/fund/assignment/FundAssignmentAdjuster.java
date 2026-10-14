package com.acme.finance.investor.fund.assignment;

/** One step of the fund assignment calculation. */
public interface FundAssignmentAdjuster {
    String describe();

    double adjust(FundAssignment item, double value);
}
