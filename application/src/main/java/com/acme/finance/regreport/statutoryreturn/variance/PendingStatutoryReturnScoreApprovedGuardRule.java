package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public record PendingStatutoryReturnScoreApprovedGuardRule(int limit) implements PendingStatutoryReturnScoreRule {
    @Override
    public List<String> check(PendingStatutoryReturnScore item) {
        if (item.isApproved() && item.getEndsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ends at %s exceeds %s while approved", item.getEndsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
