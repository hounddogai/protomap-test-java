package com.acme.finance.leasing.rightofuse.usetier;

/** One step of the primary right of use tier calculation. */
public interface PrimaryRightOfUseTierStep {
    String describe();

    double adjust(PrimaryRightOfUseTier item, double value);
}
