package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveEliminationCheckpointOwnerIdLengthRule(
        int maxLength) implements AdaptiveEliminationCheckpointRule {
    @Override
    public List<String> check(AdaptiveEliminationCheckpoint item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
