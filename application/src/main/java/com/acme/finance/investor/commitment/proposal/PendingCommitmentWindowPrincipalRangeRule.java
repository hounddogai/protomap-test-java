package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record PendingCommitmentWindowPrincipalRangeRule(double min, double max) implements PendingCommitmentWindowRule {
    @Override
    public List<String> check(PendingCommitmentWindow item) {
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
