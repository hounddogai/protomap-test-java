package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SubmissionDraftAllowedTitleRule(List<String> allowed) implements SubmissionDraftRule {
    @Override
    public List<String> check(SubmissionDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is unknown", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
