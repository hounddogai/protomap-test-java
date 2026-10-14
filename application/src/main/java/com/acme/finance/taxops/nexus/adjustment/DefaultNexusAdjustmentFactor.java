package com.acme.finance.taxops.nexus.adjustment;

/** One step of the default nexus adjustment calculation. */
public interface DefaultNexusAdjustmentFactor {
    String describe();

    double adjust(DefaultNexusAdjustment item, double value);
}
