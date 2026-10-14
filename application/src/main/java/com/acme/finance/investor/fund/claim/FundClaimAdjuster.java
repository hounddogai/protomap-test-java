package com.acme.finance.investor.fund.claim;

/** One step of the fund claim calculation. */
public interface FundClaimAdjuster {
    String describe();

    double adjust(FundClaim item, double value);
}
