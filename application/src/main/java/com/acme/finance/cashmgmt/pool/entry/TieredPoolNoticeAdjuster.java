package com.acme.finance.cashmgmt.pool.entry;

/** One step of the tiered pool notice calculation. */
public interface TieredPoolNoticeAdjuster {
    String describe();

    double adjust(TieredPoolNotice item, double value);
}
