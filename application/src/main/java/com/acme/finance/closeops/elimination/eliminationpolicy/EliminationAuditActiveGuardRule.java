package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.List;

public record EliminationAuditActiveGuardRule(double limit) implements EliminationAuditRule {
    @Override
    public List<String> check(EliminationAudit item) {
        if (item.isActive() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while active", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
