package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;
import java.util.List;

public record EliminationTargetPinnedGuardRule(int limit) implements EliminationTargetRule {
    @Override
    public List<String> check(EliminationTarget item) {
        if (item.isPinned() && item.getExpiresAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("expires at %s exceeds %s while pinned", item.getExpiresAt(), limit)));
        }
        return new ArrayList<>();
    }
}
