package com.acme.finance.regreport.attestation.cycle;

public record PercentAttestationProposalAdjuster(double percent) implements AttestationProposalFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AttestationProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
