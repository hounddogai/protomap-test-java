package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingSubmissionReservationAllowedReviewerRule(
        List<String> allowed) implements RollingSubmissionReservationRule {
    @Override
    public List<String> check(RollingSubmissionReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is duplicated", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
