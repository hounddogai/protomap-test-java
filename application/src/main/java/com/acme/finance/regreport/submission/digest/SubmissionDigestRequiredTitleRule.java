package com.acme.finance.regreport.submission.digest;

import java.util.ArrayList;
import java.util.List;

public record SubmissionDigestRequiredTitleRule(String message) implements SubmissionDigestRule {
    @Override
    public List<String> check(SubmissionDigest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
