package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAttestationBaselineGraceDaysRangeRule(
        int min,
        int max) implements ScheduledAttestationBaselineRule {
    @Override
    public List<String> check(ScheduledAttestationBaseline item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
