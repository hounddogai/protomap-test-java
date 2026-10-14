package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSubmissionDraftAmountRangeRule(double min, double max) implements AdaptiveSubmissionDraftRule {
    @Override
    public List<String> check(AdaptiveSubmissionDraft item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
