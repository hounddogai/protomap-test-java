package com.acme.finance.taxops.nexus.bundle;

/** One step of the adaptive nexus bundle calculation. */
public interface AdaptiveNexusBundleAdjuster {
    String describe();

    double adjust(AdaptiveNexusBundle item, double value);
}
