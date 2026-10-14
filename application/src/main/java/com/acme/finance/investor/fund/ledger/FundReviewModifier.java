package com.acme.finance.investor.fund.ledger;

/** One step of the fund review calculation. */
public interface FundReviewModifier {
    String describe();

    double adjust(FundReview item, double value);
}
