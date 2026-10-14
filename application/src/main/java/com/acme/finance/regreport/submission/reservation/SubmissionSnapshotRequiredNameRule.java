package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSnapshotRequiredNameRule(String message) implements SubmissionSnapshotRule {
    @Override
    public List<String> check(SubmissionSnapshot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
