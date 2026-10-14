package com.acme.finance.regreport.attestation.milestone;

import java.util.ArrayList;
import java.util.List;

public record AttestationMilestoneInterestRateRangeRule(double min, double max) implements AttestationMilestoneRule {
    @Override
    public List<String> check(AttestationMilestone item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
