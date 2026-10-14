package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SubmissionAllocationCodePrefixRule(String prefix) implements SubmissionAllocationRule {
    @Override
    public List<String> check(SubmissionAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
