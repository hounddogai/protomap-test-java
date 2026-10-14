package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record ScenarioOverrideArchivedGuardRule(double limit) implements ScenarioOverrideRule {
    @Override
    public List<String> check(ScenarioOverride item) {
        if (item.isArchived() && item.getTaxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tax rate %s exceeds %s while archived", item.getTaxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
