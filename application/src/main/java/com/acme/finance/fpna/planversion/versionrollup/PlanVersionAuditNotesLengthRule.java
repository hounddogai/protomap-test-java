package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionAuditNotesLengthRule(int maxLength) implements PlanVersionAuditRule {
    @Override
    public List<String> check(PlanVersionAudit item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
