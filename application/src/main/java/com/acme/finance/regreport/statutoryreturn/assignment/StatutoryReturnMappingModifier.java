package com.acme.finance.regreport.statutoryreturn.assignment;

/** One step of the statutory return mapping calculation. */
public interface StatutoryReturnMappingModifier {
    String describe();

    double adjust(StatutoryReturnMapping item, double value);
}
