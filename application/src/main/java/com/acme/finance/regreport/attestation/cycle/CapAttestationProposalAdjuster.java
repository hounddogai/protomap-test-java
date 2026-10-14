package com.acme.finance.regreport.attestation.cycle;

public record CapAttestationProposalAdjuster(double cap) implements AttestationProposalFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationProposal item, double value) {
        return Math.min(value, cap);
    }
}
