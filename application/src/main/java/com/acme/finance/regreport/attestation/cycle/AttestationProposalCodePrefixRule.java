package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AttestationProposalCodePrefixRule(String prefix) implements AttestationProposalRule {
    @Override
    public List<String> check(AttestationProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
