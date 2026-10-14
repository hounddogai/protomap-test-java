package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionAuditRequiredNotesRule(String message) implements PlanVersionAuditRule {
    @Override
    public List<String> check(PlanVersionAudit item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
