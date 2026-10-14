package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record NexusGroupPinnedGuardRule(double limit) implements NexusGroupRule {
    @Override
    public List<String> check(NexusGroup item) {
        if (item.isPinned() && item.getAmount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("amount %s exceeds %s while pinned", item.getAmount(), limit)));
        }
        return new ArrayList<>();
    }
}
