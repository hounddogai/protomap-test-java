package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record ManualSubmissionRecordRequiredCodeRule(String message) implements ManualSubmissionRecordRule {
    @Override
    public List<String> check(ManualSubmissionRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
