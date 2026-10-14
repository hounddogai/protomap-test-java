package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationEntryLimitRangeRule(int min, int max) implements AdaptiveAttestationEntryRule {
    @Override
    public List<String> check(AdaptiveAttestationEntry item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
