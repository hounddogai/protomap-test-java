package com.acme.finance.taxops.nexus.recorditem;

/** One step of the nexus slot calculation. */
public interface NexusSlotModifier {
    String describe();

    double adjust(NexusSlot item, double value);
}
