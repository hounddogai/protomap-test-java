package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AttestationProposalAllowedCodeRule(List<String> allowed) implements AttestationProposalRule {
    @Override
    public List<String> check(AttestationProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
