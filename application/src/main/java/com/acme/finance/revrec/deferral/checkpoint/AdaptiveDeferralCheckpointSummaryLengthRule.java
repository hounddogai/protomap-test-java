package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDeferralCheckpointSummaryLengthRule(int maxLength) implements AdaptiveDeferralCheckpointRule {
    @Override
    public List<String> check(AdaptiveDeferralCheckpoint item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
