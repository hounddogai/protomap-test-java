package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public record AttestationProposalCategoryLengthRule(int maxLength) implements AttestationProposalRule {
    @Override
    public List<String> check(AttestationProposal item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
