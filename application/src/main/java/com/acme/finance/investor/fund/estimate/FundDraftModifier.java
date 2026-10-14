package com.acme.finance.investor.fund.estimate;

/** One step of the fund draft calculation. */
public interface FundDraftModifier {
    String describe();

    double adjust(FundDraft item, double value);
}
