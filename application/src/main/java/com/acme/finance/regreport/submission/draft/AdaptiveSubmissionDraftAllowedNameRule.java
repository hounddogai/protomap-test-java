package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveSubmissionDraftAllowedNameRule(List<String> allowed) implements AdaptiveSubmissionDraftRule {
    @Override
    public List<String> check(AdaptiveSubmissionDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is not allowed", item.getName())));
        }
        return new ArrayList<>();
    }
}
