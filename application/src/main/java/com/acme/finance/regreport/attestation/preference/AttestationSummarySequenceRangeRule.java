package com.acme.finance.regreport.attestation.preference;

import java.util.ArrayList;
import java.util.List;

public record AttestationSummarySequenceRangeRule(int min, int max) implements AttestationSummaryRule {
    @Override
    public List<String> check(AttestationSummary item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
