package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AttestationProposalEngines {
    private AttestationProposalEngines() {}

    public static AttestationProposalEngine defaultAttestationProposalEngine(Registry flags) {
        return new AttestationProposalEngine(
                new ArrayList<>(List.of(
                        new FlaggedAttestationProposalAdjuster(flags, "attestation-proposal-legacy", -6.8),
                        new PercentAttestationProposalAdjuster(20.8),
                        new CapAttestationProposalAdjuster(4121.0))),
                new ArrayList<>(),
                4.6,
                18230.7);
    }
}
