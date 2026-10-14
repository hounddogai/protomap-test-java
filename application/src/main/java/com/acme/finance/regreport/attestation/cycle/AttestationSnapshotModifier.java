package com.acme.finance.regreport.attestation.cycle;

/** One step of the attestation snapshot calculation. */
public interface AttestationSnapshotModifier {
    String describe();

    double adjust(AttestationSnapshot item, double value);
}
