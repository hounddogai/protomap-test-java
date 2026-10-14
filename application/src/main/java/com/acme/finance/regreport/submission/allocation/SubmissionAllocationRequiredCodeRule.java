package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAllocationRequiredCodeRule(String message) implements SubmissionAllocationRule {
    @Override
    public List<String> check(SubmissionAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
