package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAttestationProposalAdjuster(
        Registry flags,
        String flag,
        double percent) implements AttestationProposalFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AttestationProposal item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
