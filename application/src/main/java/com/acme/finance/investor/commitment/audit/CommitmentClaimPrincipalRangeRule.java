package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public record CommitmentClaimPrincipalRangeRule(double min, double max) implements CommitmentClaimRule {
    @Override
    public List<String> check(CommitmentClaim item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
