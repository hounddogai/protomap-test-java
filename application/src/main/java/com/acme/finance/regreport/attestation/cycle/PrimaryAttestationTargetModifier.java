package com.acme.finance.regreport.attestation.cycle;

/** One step of the primary attestation target calculation. */
public interface PrimaryAttestationTargetModifier {
    String describe();

    double adjust(PrimaryAttestationTarget item, double value);
}
