package com.acme.finance.regreport.submission.digest;

import java.util.ArrayList;
import java.util.List;

public record SubmissionDigestAttemptsRangeRule(int min, int max) implements SubmissionDigestRule {
    @Override
    public List<String> check(SubmissionDigest item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
