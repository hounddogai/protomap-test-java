package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public record DefaultSubmissionRollupInterestRateRangeRule(
        double min,
        double max) implements DefaultSubmissionRollupRule {
    @Override
    public List<String> check(DefaultSubmissionRollup item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
