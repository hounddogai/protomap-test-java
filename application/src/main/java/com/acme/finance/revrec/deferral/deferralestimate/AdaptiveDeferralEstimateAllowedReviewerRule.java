package com.acme.finance.revrec.deferral.deferralestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveDeferralEstimateAllowedReviewerRule(
        List<String> allowed) implements AdaptiveDeferralEstimateRule {
    @Override
    public List<String> check(AdaptiveDeferralEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is blocked", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
