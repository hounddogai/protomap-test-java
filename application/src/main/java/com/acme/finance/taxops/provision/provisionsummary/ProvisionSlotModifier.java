package com.acme.finance.taxops.provision.provisionsummary;

/** One step of the provision slot calculation. */
public interface ProvisionSlotModifier {
    String describe();

    double adjust(ProvisionSlot item, double value);
}
