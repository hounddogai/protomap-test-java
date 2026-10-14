package com.acme.finance.investor.capitalcall.agreement;

/** One step of the manual capital call mapping calculation. */
public interface ManualCapitalCallMappingModifier {
    String describe();

    double adjust(ManualCapitalCallMapping item, double value);
}
