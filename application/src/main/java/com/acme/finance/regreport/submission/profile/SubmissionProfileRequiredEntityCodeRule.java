package com.acme.finance.regreport.submission.profile;

import java.util.ArrayList;
import java.util.List;

public record SubmissionProfileRequiredEntityCodeRule(String message) implements SubmissionProfileRule {
    @Override
    public List<String> check(SubmissionProfile item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
