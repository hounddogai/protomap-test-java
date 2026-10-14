package com.acme.finance.investor.fund.snapshot;

/** One step of the legacy fund target calculation. */
public interface LegacyFundTargetFactor {
    String describe();

    double adjust(LegacyFundTarget item, double value);
}
