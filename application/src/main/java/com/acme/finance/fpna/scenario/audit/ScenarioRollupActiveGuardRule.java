package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public record ScenarioRollupActiveGuardRule(double limit) implements ScenarioRollupRule {
    @Override
    public List<String> check(ScenarioRollup item) {
        if (item.isActive() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while active", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
