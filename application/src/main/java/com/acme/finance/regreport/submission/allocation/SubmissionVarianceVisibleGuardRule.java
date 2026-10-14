package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionVarianceVisibleGuardRule(double limit) implements SubmissionVarianceRule {
    @Override
    public List<String> check(SubmissionVariance item) {
        if (item.isVisible() && item.getCeiling() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ceiling %s exceeds %s while visible", item.getCeiling(), limit)));
        }
        return new ArrayList<>();
    }
}
