package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationProposalRequiredCodeRule(String message) implements CappedEliminationProposalRule {
    @Override
    public List<String> check(CappedEliminationProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
