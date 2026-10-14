package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public record NexusRecordActiveGuardRule(int limit) implements NexusRecordRule {
    @Override
    public List<String> check(NexusRecord item) {
        if (item.isActive() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while active", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
