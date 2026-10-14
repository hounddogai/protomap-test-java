package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.List;

public record EliminationRulePinnedGuardRule(int limit) implements EliminationRuleRule {
    @Override
    public List<String> check(EliminationRule item) {
        if (item.isPinned() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while pinned", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
