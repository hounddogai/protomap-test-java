package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record FilingAuditNotesLengthRule(int maxLength) implements FilingAuditRule {
    @Override
    public List<String> check(FilingAudit item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
