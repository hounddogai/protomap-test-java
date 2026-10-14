package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public record DefaultSubmissionRollupMarginRangeRule(double min, double max) implements DefaultSubmissionRollupRule {
    @Override
    public List<String> check(DefaultSubmissionRollup item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
