package com.acme.finance.taxops.nexus.recorditem;

/** One step of the default nexus batch calculation. */
public interface DefaultNexusBatchAdjuster {
    String describe();

    double adjust(DefaultNexusBatch item, double value);
}
