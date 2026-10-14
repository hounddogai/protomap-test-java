package com.acme.finance.cashmgmt.pool.manifest;

/** One step of the legacy pool manifest calculation. */
public interface LegacyPoolManifestFactor {
    String describe();

    double adjust(LegacyPoolManifest item, double value);
}
