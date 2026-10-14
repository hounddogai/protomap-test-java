package com.acme.finance.credit.covenant.rule;

/** One step of the rolling covenant baseline calculation. */
public interface RollingCovenantBaselineModifier {
    String describe();

    double adjust(RollingCovenantBaseline item, double value);
}
