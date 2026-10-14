package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveCommitmentProposalAllowedCodeRule(
        List<String> allowed) implements AdaptiveCommitmentProposalRule {
    @Override
    public List<String> check(AdaptiveCommitmentProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
