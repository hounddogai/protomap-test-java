package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScenarioTargetArchivedGuardRule(int limit) implements ScenarioTargetRule {
    @Override
    public List<String> check(ScenarioTarget item) {
        if (item.isArchived() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while archived", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
