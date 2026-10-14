package com.acme.finance.investor.commitment.allocation;

import java.util.ArrayList;
import java.util.List;

public record CommitmentGroupArchivedGuardRule(int limit) implements CommitmentGroupRule {
    @Override
    public List<String> check(CommitmentGroup item) {
        if (item.isArchived() && item.getStartsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("starts at %s exceeds %s while archived", item.getStartsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
