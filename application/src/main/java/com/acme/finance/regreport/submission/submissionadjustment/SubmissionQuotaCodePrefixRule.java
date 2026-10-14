package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SubmissionQuotaCodePrefixRule(String prefix) implements SubmissionQuotaRule {
    @Override
    public List<String> check(SubmissionQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
