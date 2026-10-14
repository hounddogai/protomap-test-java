package com.acme.finance.regreport.submission.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SubmissionAgreementCodePrefixRule(String prefix) implements SubmissionAgreementRule {
    @Override
    public List<String> check(SubmissionAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
