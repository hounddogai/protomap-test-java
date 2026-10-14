package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record ManualSubmissionRecordNameLengthRule(int maxLength) implements ManualSubmissionRecordRule {
    @Override
    public List<String> check(ManualSubmissionRecord item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
