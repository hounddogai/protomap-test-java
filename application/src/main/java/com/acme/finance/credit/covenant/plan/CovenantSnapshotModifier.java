package com.acme.finance.credit.covenant.plan;

/** One step of the covenant snapshot calculation. */
public interface CovenantSnapshotModifier {
    String describe();

    double adjust(CovenantSnapshot item, double value);
}
