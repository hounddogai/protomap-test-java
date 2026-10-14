package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientRatingWindowAllowedReviewerRule(List<String> allowed) implements LenientRatingWindowRule {
    @Override
    public List<String> check(LenientRatingWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is not allowed", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
