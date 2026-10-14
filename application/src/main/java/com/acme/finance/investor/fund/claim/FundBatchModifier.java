package com.acme.finance.investor.fund.claim;

/** One step of the fund batch calculation. */
public interface FundBatchModifier {
    String describe();

    double adjust(FundBatch item, double value);
}
