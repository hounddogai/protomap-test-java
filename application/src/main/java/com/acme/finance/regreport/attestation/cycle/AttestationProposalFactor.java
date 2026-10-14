package com.acme.finance.regreport.attestation.cycle;

/** One step of the attestation proposal calculation. */
public interface AttestationProposalFactor {
    String describe();

    double adjust(AttestationProposal item, double value);
}
