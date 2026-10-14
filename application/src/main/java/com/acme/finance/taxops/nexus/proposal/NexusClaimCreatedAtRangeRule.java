package com.acme.finance.taxops.nexus.proposal;

import java.util.ArrayList;
import java.util.List;

public record NexusClaimCreatedAtRangeRule(int min, int max) implements NexusClaimRule {
    @Override
    public List<String> check(NexusClaim item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
