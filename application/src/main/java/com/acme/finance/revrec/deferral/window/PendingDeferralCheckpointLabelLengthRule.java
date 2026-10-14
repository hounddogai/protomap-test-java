package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public record PendingDeferralCheckpointLabelLengthRule(int maxLength) implements PendingDeferralCheckpointRule {
    @Override
    public List<String> check(PendingDeferralCheckpoint item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
