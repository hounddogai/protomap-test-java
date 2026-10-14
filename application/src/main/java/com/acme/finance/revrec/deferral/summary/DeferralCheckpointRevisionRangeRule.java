package com.acme.finance.revrec.deferral.summary;

import java.util.ArrayList;
import java.util.List;

public record DeferralCheckpointRevisionRangeRule(int min, int max) implements DeferralCheckpointRule {
    @Override
    public List<String> check(DeferralCheckpoint item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
