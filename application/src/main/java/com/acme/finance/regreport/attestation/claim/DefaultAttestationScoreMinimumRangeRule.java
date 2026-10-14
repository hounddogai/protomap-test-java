package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultAttestationScoreMinimumRangeRule(double min, double max) implements DefaultAttestationScoreRule {
    @Override
    public List<String> check(DefaultAttestationScore item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
