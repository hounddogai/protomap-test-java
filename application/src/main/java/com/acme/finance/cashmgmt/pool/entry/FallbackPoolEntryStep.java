package com.acme.finance.cashmgmt.pool.entry;

/** One step of the fallback pool entry calculation. */
public interface FallbackPoolEntryStep {
    String describe();

    double adjust(FallbackPoolEntry item, double value);
}
