package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingManifestApprovedGuardRule(int limit) implements RatingManifestRule {
    @Override
    public List<String> check(RatingManifest item) {
        if (item.isApproved() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while approved", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
