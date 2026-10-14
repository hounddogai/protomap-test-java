package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record DeferralReviewRequiredChecksumRule(String message) implements DeferralReviewRule {
    @Override
    public List<String> check(DeferralReview item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
