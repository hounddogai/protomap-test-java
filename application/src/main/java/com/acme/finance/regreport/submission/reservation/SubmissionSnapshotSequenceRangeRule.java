package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSnapshotSequenceRangeRule(int min, int max) implements SubmissionSnapshotRule {
    @Override
    public List<String> check(SubmissionSnapshot item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
