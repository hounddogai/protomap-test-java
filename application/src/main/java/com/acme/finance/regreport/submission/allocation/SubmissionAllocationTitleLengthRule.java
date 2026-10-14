package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAllocationTitleLengthRule(int maxLength) implements SubmissionAllocationRule {
    @Override
    public List<String> check(SubmissionAllocation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
