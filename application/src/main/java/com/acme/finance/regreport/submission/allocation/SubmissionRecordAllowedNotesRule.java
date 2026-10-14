package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SubmissionRecordAllowedNotesRule(List<String> allowed) implements SubmissionRecordRule {
    @Override
    public List<String> check(SubmissionRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is missing", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
