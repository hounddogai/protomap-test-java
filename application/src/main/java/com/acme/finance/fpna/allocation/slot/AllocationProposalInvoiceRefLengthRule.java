package com.acme.finance.fpna.allocation.slot;

import java.util.ArrayList;
import java.util.List;

public record AllocationProposalInvoiceRefLengthRule(int maxLength) implements AllocationProposalRule {
    @Override
    public List<String> check(AllocationProposal item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
