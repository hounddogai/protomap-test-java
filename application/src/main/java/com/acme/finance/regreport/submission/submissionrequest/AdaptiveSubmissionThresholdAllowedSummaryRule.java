package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveSubmissionThresholdAllowedSummaryRule(
        List<String> allowed) implements AdaptiveSubmissionThresholdRule {
    @Override
    public List<String> check(AdaptiveSubmissionThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is unknown", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
