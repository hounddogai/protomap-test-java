package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public record AttestationCycleApprovalLimitRangeRule(double min, double max) implements AttestationCycleRule {
    @Override
    public List<String> check(AttestationCycle item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
