package com.acme.finance.leasing.remeasurement.proposal;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementProposalDurationMinutesRangeRule(int min, int max) implements RemeasurementProposalRule {
    @Override
    public List<String> check(RemeasurementProposal item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
