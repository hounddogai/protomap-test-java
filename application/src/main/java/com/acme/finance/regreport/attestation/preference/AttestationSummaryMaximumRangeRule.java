package com.acme.finance.regreport.attestation.preference;

import java.util.ArrayList;
import java.util.List;

public record AttestationSummaryMaximumRangeRule(double min, double max) implements AttestationSummaryRule {
    @Override
    public List<String> check(AttestationSummary item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
