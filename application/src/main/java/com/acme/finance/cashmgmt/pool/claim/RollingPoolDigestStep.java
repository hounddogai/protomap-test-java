package com.acme.finance.cashmgmt.pool.claim;

/** One step of the rolling pool digest calculation. */
public interface RollingPoolDigestStep {
    String describe();

    double adjust(RollingPoolDigest item, double value);
}
