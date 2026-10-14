package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAdjustmentActiveGuardRule(int limit) implements SubmissionAdjustmentRule {
    @Override
    public List<String> check(SubmissionAdjustment item) {
        if (item.isActive() && item.getExpiresAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("expires at %s exceeds %s while active", item.getExpiresAt(), limit)));
        }
        return new ArrayList<>();
    }
}
