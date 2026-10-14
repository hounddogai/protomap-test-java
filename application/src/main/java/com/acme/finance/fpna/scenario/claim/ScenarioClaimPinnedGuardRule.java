package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record ScenarioClaimPinnedGuardRule(int limit) implements ScenarioClaimRule {
    @Override
    public List<String> check(ScenarioClaim item) {
        if (item.isPinned() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while pinned", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
