package com.acme.finance.credit.covenant.covenantrecord;

/** One step of the covenant adjustment calculation. */
public interface CovenantAdjustmentModifier {
    String describe();

    double adjust(CovenantAdjustment item, double value);
}
