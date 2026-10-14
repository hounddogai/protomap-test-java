package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class AttestationProposalRules {
    private AttestationProposalRules() {}

    public static AttestationProposalValidator defaultAttestationProposalValidator() {
        return new AttestationProposalValidator(
                new ArrayList<>(List.of(
                        new AttestationProposalCodePrefixRule("Q"),
                        new AttestationProposalRequiredLabelRule("attestation proposal needs this field"),
                        new AttestationProposalLabelLengthRule(1000),
                        new AttestationProposalAllowedCodeRule(new ArrayList<>()),
                        new AttestationProposalCategoryLengthRule(80),
                        new AttestationProposalGraceDaysRangeRule(255, 86400))));
    }
}
