package com.acme.finance.closeops.elimination.audit;

import java.util.ArrayList;
import java.util.List;

public record LenientEliminationAuditNameLengthRule(int maxLength) implements LenientEliminationAuditRule {
    @Override
    public List<String> check(LenientEliminationAudit item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
