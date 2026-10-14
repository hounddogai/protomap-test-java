package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationPolicySequenceRangeRule(int min, int max) implements AdaptiveAttestationPolicyRule {
    @Override
    public List<String> check(AdaptiveAttestationPolicy item) {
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
