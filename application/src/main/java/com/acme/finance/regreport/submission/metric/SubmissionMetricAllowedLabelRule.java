package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SubmissionMetricAllowedLabelRule(List<String> allowed) implements SubmissionMetricRule {
    @Override
    public List<String> check(SubmissionMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is unknown", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
