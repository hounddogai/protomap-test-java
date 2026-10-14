package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAuditCodeLengthRule(int maxLength) implements SubmissionAuditRule {
    @Override
    public List<String> check(SubmissionAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
