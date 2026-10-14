package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SubmissionSlotCodePrefixRule(String prefix) implements SubmissionSlotRule {
    @Override
    public List<String> check(SubmissionSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
