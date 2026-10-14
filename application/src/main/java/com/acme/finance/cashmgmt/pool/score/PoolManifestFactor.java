package com.acme.finance.cashmgmt.pool.score;

/** One step of the pool manifest calculation. */
public interface PoolManifestFactor {
    String describe();

    double adjust(PoolManifest item, double value);
}
