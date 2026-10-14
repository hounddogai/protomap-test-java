package com.acme.finance.regreport.attestation.tier;

/** One step of the pending attestation milestone calculation. */
public interface PendingAttestationMilestoneFactor {
    String describe();

    double adjust(PendingAttestationMilestone item, double value);
}
