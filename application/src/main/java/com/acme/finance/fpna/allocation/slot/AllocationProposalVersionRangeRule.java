package com.acme.finance.fpna.allocation.slot;

import java.util.ArrayList;
import java.util.List;

public record AllocationProposalVersionRangeRule(int min, int max) implements AllocationProposalRule {
    @Override
    public List<String> check(AllocationProposal item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
