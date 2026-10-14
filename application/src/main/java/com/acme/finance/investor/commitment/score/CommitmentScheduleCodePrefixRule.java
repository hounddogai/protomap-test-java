package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CommitmentScheduleCodePrefixRule(String prefix) implements CommitmentScheduleRule {
    @Override
    public List<String> check(CommitmentSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
