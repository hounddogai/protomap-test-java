package com.acme.finance.taxops.nexus.overrideitem;

/** One step of the batched nexus profile calculation. */
public interface BatchedNexusProfileAdjuster {
    String describe();

    double adjust(BatchedNexusProfile item, double value);
}
