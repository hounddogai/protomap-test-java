package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAuditRequiredUnitRule(String message) implements SubmissionAuditRule {
    @Override
    public List<String> check(SubmissionAudit item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
