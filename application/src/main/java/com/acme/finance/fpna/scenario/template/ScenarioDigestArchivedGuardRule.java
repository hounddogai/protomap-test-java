package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public record ScenarioDigestArchivedGuardRule(double limit) implements ScenarioDigestRule {
    @Override
    public List<String> check(ScenarioDigest item) {
        if (item.isArchived() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while archived", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
