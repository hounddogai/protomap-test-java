package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionGroupRequiredNotesRule(String message) implements SubmissionGroupRule {
    @Override
    public List<String> check(SubmissionGroup item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
