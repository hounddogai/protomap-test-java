package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public record PendingDeferralCheckpointApprovalLimitRangeRule(
        double min,
        double max) implements PendingDeferralCheckpointRule {
    @Override
    public List<String> check(PendingDeferralCheckpoint item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
