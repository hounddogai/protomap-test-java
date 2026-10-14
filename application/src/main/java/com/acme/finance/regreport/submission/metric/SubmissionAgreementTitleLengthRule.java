package com.acme.finance.regreport.submission.metric;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAgreementTitleLengthRule(int maxLength) implements SubmissionAgreementRule {
    @Override
    public List<String> check(SubmissionAgreement item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
