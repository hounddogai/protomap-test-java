package com.acme.finance.investor.fund.proposal;

/** One step of the rolling fund tier calculation. */
public interface RollingFundTierModifier {
    String describe();

    double adjust(RollingFundTier item, double value);
}
