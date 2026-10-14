package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record CommitmentScheduleNameLengthRule(int maxLength) implements CommitmentScheduleRule {
    @Override
    public List<String> check(CommitmentSchedule item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
