package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingAllocationProposalCodePrefixRule(String prefix) implements PendingAllocationProposalRule {
    @Override
    public List<String> check(PendingAllocationProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
