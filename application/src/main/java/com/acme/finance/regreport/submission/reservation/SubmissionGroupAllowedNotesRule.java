package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SubmissionGroupAllowedNotesRule(List<String> allowed) implements SubmissionGroupRule {
    @Override
    public List<String> check(SubmissionGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is duplicated", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
