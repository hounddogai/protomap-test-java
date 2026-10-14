package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public record NexusPreferenceArchivedGuardRule(int limit) implements NexusPreferenceRule {
    @Override
    public List<String> check(NexusPreference item) {
        if (item.isArchived() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while archived", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
