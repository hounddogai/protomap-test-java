package com.acme.finance.fpna.allocation.slot;

import java.util.ArrayList;
import java.util.List;

public record AllocationProposalRequiredCodeRule(String message) implements AllocationProposalRule {
    @Override
    public List<String> check(AllocationProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
