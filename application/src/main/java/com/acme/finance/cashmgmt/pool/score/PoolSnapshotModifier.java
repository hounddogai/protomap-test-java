package com.acme.finance.cashmgmt.pool.score;

/** One step of the pool snapshot calculation. */
public interface PoolSnapshotModifier {
    String describe();

    double adjust(PoolSnapshot item, double value);
}
