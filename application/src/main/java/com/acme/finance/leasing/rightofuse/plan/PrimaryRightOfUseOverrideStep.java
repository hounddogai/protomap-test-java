package com.acme.finance.leasing.rightofuse.plan;

/** One step of the primary right of use override calculation. */
public interface PrimaryRightOfUseOverrideStep {
    String describe();

    double adjust(PrimaryRightOfUseOverride item, double value);
}
