package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingRenewalReviewAllowedReviewerRule(List<String> allowed) implements PendingRenewalReviewRule {
    @Override
    public List<String> check(PendingRenewalReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is unknown", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
