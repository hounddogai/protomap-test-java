package com.acme.finance.regreport.attestation.preference;

import java.util.ArrayList;
import java.util.List;

public record AttestationSummaryRevisionRangeRule(int min, int max) implements AttestationSummaryRule {
    @Override
    public List<String> check(AttestationSummary item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
