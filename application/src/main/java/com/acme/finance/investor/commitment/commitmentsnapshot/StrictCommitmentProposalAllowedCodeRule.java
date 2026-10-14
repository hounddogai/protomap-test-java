package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictCommitmentProposalAllowedCodeRule(List<String> allowed) implements StrictCommitmentProposalRule {
    @Override
    public List<String> check(StrictCommitmentProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
