package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionOverrideNotesLengthRule(int maxLength) implements PendingSubmissionOverrideRule {
    @Override
    public List<String> check(PendingSubmissionOverride item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
