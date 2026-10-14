package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public record AttestationProposalRequiredLabelRule(String message) implements AttestationProposalRule {
    @Override
    public List<String> check(AttestationProposal item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
