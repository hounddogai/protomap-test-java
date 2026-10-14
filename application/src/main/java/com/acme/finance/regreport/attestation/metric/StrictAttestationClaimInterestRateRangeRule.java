package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationClaimInterestRateRangeRule(
        double min,
        double max) implements StrictAttestationClaimRule {
    @Override
    public List<String> check(StrictAttestationClaim item) {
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
