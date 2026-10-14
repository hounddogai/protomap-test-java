package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public record DefaultSubmissionRollupCodeLengthRule(int maxLength) implements DefaultSubmissionRollupRule {
    @Override
    public List<String> check(DefaultSubmissionRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
