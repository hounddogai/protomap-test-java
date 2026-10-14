package com.acme.finance.investor.fund.mapping;

/** One step of the default fund mapping calculation. */
public interface DefaultFundMappingStep {
    String describe();

    double adjust(DefaultFundMapping item, double value);
}
