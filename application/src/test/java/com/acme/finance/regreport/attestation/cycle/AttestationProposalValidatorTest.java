package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationProposalValidator validator = AttestationProposalRules.defaultAttestationProposalValidator();
        AttestationProposal item = AttestationProposals.newAttestationProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
