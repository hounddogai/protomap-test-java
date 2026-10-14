package com.acme.finance.investor.fund.preference;

/** One step of the manual fund mapping calculation. */
public interface ManualFundMappingModifier {
    String describe();

    double adjust(ManualFundMapping item, double value);
}
