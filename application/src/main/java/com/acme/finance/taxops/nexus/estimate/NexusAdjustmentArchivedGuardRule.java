package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public record NexusAdjustmentArchivedGuardRule(double limit) implements NexusAdjustmentRule {
    @Override
    public List<String> check(NexusAdjustment item) {
        if (item.isArchived() && item.getScore() > limit) {
            return new ArrayList<>(List.of(
                    String.format("score %s exceeds %s while archived", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
