package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DeferralSegmentAllowedReviewerRule(List<String> allowed) implements DeferralSegmentRule {
    @Override
    public List<String> check(DeferralSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is blocked", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
