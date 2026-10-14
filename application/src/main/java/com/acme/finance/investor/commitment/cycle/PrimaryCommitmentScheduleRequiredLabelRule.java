package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCommitmentScheduleRequiredLabelRule(String message) implements PrimaryCommitmentScheduleRule {
    @Override
    public List<String> check(PrimaryCommitmentSchedule item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
