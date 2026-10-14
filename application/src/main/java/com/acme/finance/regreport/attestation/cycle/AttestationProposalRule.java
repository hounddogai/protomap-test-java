package com.acme.finance.regreport.attestation.cycle;

import java.util.List;

/** A rule a attestation proposal must pass. Check returns its problems, or none. */
public interface AttestationProposalRule {
    List<String> check(AttestationProposal item);
}
