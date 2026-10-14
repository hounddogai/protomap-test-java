package com.acme.finance.regreport.submission.submissionmetric;

import java.util.ArrayList;
import java.util.List;

public record SubmissionForecastRequiredLocaleRule(String message) implements SubmissionForecastRule {
    @Override
    public List<String> check(SubmissionForecast item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
