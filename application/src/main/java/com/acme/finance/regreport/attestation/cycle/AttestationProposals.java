package com.acme.finance.regreport.attestation.cycle;

public final class AttestationProposals {
    private AttestationProposals() {}

    /** Starts a attestation proposal in status created. */
    public static AttestationProposal newAttestationProposal(String code, String label) {
        return new AttestationProposal(code, label, "", "", "", "", 0, 0.0, 0, AttestationProposalStatus.CREATED);
    }
}
