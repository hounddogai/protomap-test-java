package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.List;

public record EliminationAuditRequiredCodeRule(String message) implements EliminationAuditRule {
    @Override
    public List<String> check(EliminationAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
