package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.List;

public record DeferralLedgerCreatedAtRangeRule(int min, int max) implements DeferralLedgerRule {
    @Override
    public List<String> check(DeferralLedger item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
