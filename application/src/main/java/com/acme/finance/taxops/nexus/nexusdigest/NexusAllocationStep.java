package com.acme.finance.taxops.nexus.nexusdigest;

/** One step of the nexus allocation calculation. */
public interface NexusAllocationStep {
    String describe();

    double adjust(NexusAllocation item, double value);
}
