package com.acme.finance.regreport.submission.submissionmetric;

import java.util.ArrayList;
import java.util.List;

public record SubmissionForecastCodeLengthRule(int maxLength) implements SubmissionForecastRule {
    @Override
    public List<String> check(SubmissionForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
