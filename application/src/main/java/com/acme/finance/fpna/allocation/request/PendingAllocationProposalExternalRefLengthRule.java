package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;

public record PendingAllocationProposalExternalRefLengthRule(int maxLength) implements PendingAllocationProposalRule {
    @Override
    public List<String> check(PendingAllocationProposal item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
