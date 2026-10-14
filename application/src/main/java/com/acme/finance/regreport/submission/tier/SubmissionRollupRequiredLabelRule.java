package com.acme.finance.regreport.submission.tier;

import java.util.ArrayList;
import java.util.List;

public record SubmissionRollupRequiredLabelRule(String message) implements SubmissionRollupRule {
    @Override
    public List<String> check(SubmissionRollup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
