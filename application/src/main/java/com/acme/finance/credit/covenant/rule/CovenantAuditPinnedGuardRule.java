package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record CovenantAuditPinnedGuardRule(int limit) implements CovenantAuditRule {
    @Override
    public List<String> check(CovenantAudit item) {
        if (item.isPinned() && item.getUpdatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("updated at %s exceeds %s while pinned", item.getUpdatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
