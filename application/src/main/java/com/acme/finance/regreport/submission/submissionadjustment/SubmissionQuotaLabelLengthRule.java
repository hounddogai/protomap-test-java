package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;

public record SubmissionQuotaLabelLengthRule(int maxLength) implements SubmissionQuotaRule {
    @Override
    public List<String> check(SubmissionQuota item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
