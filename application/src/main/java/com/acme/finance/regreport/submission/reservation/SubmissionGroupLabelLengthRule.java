package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionGroupLabelLengthRule(int maxLength) implements SubmissionGroupRule {
    @Override
    public List<String> check(SubmissionGroup item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
