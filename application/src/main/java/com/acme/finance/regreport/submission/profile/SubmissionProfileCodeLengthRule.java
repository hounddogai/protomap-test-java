package com.acme.finance.regreport.submission.profile;

import java.util.ArrayList;
import java.util.List;

public record SubmissionProfileCodeLengthRule(int maxLength) implements SubmissionProfileRule {
    @Override
    public List<String> check(SubmissionProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
