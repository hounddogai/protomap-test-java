package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public record SubmissionRequestRequiredPhoneRule(String message) implements SubmissionRequestRule {
    @Override
    public List<String> check(SubmissionRequest item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
