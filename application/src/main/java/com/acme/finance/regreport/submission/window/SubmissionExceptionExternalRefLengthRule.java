package com.acme.finance.regreport.submission.window;

import java.util.ArrayList;
import java.util.List;

public record SubmissionExceptionExternalRefLengthRule(int maxLength) implements SubmissionExceptionRule {
    @Override
    public List<String> check(SubmissionException item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
