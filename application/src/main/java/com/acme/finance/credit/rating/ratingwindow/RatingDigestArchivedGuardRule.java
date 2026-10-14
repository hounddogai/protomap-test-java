package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public record RatingDigestArchivedGuardRule(double limit) implements RatingDigestRule {
    @Override
    public List<String> check(RatingDigest item) {
        if (item.isArchived() && item.getApprovalLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("approval limit %s exceeds %s while archived", item.getApprovalLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
