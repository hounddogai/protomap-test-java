package com.acme.finance.cashmgmt.sweep.manifest;

/** One step of the sweep manifest calculation. */
public interface SweepManifestAdjuster {
    String describe();

    double adjust(SweepManifest item, double value);
}
