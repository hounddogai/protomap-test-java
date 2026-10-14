package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record CommitmentScheduleRequiredNameRule(String message) implements CommitmentScheduleRule {
    @Override
    public List<String> check(CommitmentSchedule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
