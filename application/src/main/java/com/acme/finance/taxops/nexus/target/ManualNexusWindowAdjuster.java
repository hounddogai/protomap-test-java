package com.acme.finance.taxops.nexus.target;

/** One step of the manual nexus window calculation. */
public interface ManualNexusWindowAdjuster {
    String describe();

    double adjust(ManualNexusWindow item, double value);
}
