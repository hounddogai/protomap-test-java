package com.acme.finance.regreport.submission.target;

import java.util.ArrayList;
import java.util.List;

public record SubmissionTargetCodeLengthRule(int maxLength) implements SubmissionTargetRule {
    @Override
    public List<String> check(SubmissionTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
