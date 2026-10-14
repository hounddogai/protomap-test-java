package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public record CommitmentAuditDurationMinutesRangeRule(int min, int max) implements CommitmentAuditRule {
    @Override
    public List<String> check(CommitmentAudit item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
