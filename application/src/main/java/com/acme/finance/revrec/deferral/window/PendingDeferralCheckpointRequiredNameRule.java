package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public record PendingDeferralCheckpointRequiredNameRule(String message) implements PendingDeferralCheckpointRule {
    @Override
    public List<String> check(PendingDeferralCheckpoint item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
