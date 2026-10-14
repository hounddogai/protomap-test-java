package com.acme.finance.investor.fund.claim;

/** One step of the fund notice calculation. */
public interface FundNoticeStep {
    String describe();

    double adjust(FundNotice item, double value);
}
