package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.ArrayList;
import java.util.List;

public record RegionalScenarioAuditPinnedGuardRule(double limit) implements RegionalScenarioAuditRule {
    @Override
    public List<String> check(RegionalScenarioAudit item) {
        if (item.isPinned() && item.getScore() > limit) {
            return new ArrayList<>(List.of(String.format("score %s exceeds %s while pinned", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
