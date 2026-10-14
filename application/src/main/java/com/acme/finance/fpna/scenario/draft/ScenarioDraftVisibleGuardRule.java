package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public record ScenarioDraftVisibleGuardRule(int limit) implements ScenarioDraftRule {
    @Override
    public List<String> check(ScenarioDraft item) {
        if (item.isVisible() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while visible", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
