package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSubmissionDraftNameLengthRule(int maxLength) implements AdaptiveSubmissionDraftRule {
    @Override
    public List<String> check(AdaptiveSubmissionDraft item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
