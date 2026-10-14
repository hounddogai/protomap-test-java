package com.acme.finance.regreport.submission.metric;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAgreementRequiredExternalRefRule(String message) implements SubmissionAgreementRule {
    @Override
    public List<String> check(SubmissionAgreement item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
