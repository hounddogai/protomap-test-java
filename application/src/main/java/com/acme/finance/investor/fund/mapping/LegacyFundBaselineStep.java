package com.acme.finance.investor.fund.mapping;

/** One step of the legacy fund baseline calculation. */
public interface LegacyFundBaselineStep {
    String describe();

    double adjust(LegacyFundBaseline item, double value);
}
