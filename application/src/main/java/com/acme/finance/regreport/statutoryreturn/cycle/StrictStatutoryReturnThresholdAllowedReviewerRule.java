package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnThresholdAllowedReviewerRule(
        List<String> allowed) implements StrictStatutoryReturnThresholdRule {
    @Override
    public List<String> check(StrictStatutoryReturnThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is below minimum", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
