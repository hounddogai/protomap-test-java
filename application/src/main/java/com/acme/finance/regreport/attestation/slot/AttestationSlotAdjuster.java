package com.acme.finance.regreport.attestation.slot;

/** One step of the attestation slot calculation. */
public interface AttestationSlotAdjuster {
    String describe();

    double adjust(AttestationSlot item, double value);
}
