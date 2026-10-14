package com.acme.finance.investor.fund.tier;

/** One step of the seasonal fund record calculation. */
public interface SeasonalFundRecordModifier {
    String describe();

    double adjust(SeasonalFundRecord item, double value);
}
