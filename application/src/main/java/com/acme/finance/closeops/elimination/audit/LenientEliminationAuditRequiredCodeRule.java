package com.acme.finance.closeops.elimination.audit;

import java.util.ArrayList;
import java.util.List;

public record LenientEliminationAuditRequiredCodeRule(String message) implements LenientEliminationAuditRule {
    @Override
    public List<String> check(LenientEliminationAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
