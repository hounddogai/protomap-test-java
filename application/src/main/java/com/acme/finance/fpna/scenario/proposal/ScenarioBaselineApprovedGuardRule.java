package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScenarioBaselineApprovedGuardRule(int limit) implements ScenarioBaselineRule {
    @Override
    public List<String> check(ScenarioBaseline item) {
        if (item.isApproved() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while approved", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
