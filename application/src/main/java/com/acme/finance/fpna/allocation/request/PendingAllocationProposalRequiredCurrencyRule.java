package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;

public record PendingAllocationProposalRequiredCurrencyRule(String message) implements PendingAllocationProposalRule {
    @Override
    public List<String> check(PendingAllocationProposal item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
