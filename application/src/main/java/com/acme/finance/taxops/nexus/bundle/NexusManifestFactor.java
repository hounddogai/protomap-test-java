package com.acme.finance.taxops.nexus.bundle;

/** One step of the nexus manifest calculation. */
public interface NexusManifestFactor {
    String describe();

    double adjust(NexusManifest item, double value);
}
