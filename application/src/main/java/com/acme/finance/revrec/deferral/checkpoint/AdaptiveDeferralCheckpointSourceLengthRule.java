package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDeferralCheckpointSourceLengthRule(int maxLength) implements AdaptiveDeferralCheckpointRule {
    @Override
    public List<String> check(AdaptiveDeferralCheckpoint item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
