package com.acme.finance.closeops.periodclose.mapping;

/** One step of the period close mapping calculation. */
public interface PeriodCloseMappingModifier {
    String describe();

    double adjust(PeriodCloseMapping item, double value);
}
